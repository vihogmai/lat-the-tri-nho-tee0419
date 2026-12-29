package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.RecordStorage
import com.example.model.AppScreen
import com.example.model.CardItem
import com.example.model.Difficulty
import com.example.model.GameRecord
import com.example.model.GameUiState
import com.example.model.calculateStars
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GameViewModel(
    private val recordStorage: RecordStorage,
    private val timeProvider: () -> Long = { System.nanoTime() / 1_000_000L }
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        GameUiState(
            records = recordStorage.getAllRecords(),
            darkThemeOverride = recordStorage.getDarkThemePreference()
        )
    )
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    private var firstFlippedCardId: Int? = null
    private var startTimestampMs: Long? = null
    private var pausedAtMs: Long? = null
    private var timerJob: Job? = null
    private var mismatchJob: Job? = null

    fun startGame(difficulty: Difficulty) {
        cancelActiveJobs()
        firstFlippedCardId = null
        startTimestampMs = null
        pausedAtMs = null

        val deck = createShuffledDeck(difficulty.pairCount)
        _uiState.update { state ->
            state.copy(
                currentScreen = AppScreen.GAME,
                selectedDifficulty = difficulty,
                cards = deck,
                moves = 0,
                matchedPairs = 0,
                elapsedSeconds = 0,
                hasStarted = false,
                isInputLocked = false,
                isGameWon = false,
                isNewRecord = false,
                earnedStars = 0,
                records = recordStorage.getAllRecords()
            )
        }
    }

    fun restartGame() {
        startGame(_uiState.value.selectedDifficulty)
    }

    fun goHome() {
        cancelActiveJobs()
        firstFlippedCardId = null
        startTimestampMs = null
        pausedAtMs = null
        _uiState.update { state ->
            state.copy(
                currentScreen = AppScreen.HOME,
                isInputLocked = false,
                records = recordStorage.getAllRecords()
            )
        }
    }

    fun openHowToPlay() {
        _uiState.update { it.copy(showHowToPlayDialog = true) }
    }

    fun closeHowToPlay() {
        _uiState.update { it.copy(showHowToPlayDialog = false) }
    }

    fun requestResetRecords() {
        _uiState.update { it.copy(showResetRecordsDialog = true) }
    }

    fun dismissResetRecords() {
        _uiState.update { it.copy(showResetRecordsDialog = false) }
    }

    fun confirmResetRecords() {
        recordStorage.clearAllRecords()
        _uiState.update {
            it.copy(
                records = emptyMap(),
                showResetRecordsDialog = false
            )
        }
    }

    fun toggleDarkTheme(currentlyDark: Boolean) {
        val nextDark = !currentlyDark
        recordStorage.saveDarkThemePreference(nextDark)
        _uiState.update { it.copy(darkThemeOverride = nextDark) }
    }

    fun onAppPaused() {
        val state = _uiState.value
        if (state.currentScreen == AppScreen.GAME && state.hasStarted && !state.isGameWon) {
            if (pausedAtMs == null) {
                pausedAtMs = timeProvider()
            }
            timerJob?.cancel()
            timerJob = null
        }
    }

    fun onAppResumed() {
        val state = _uiState.value
        if (state.currentScreen == AppScreen.GAME && state.hasStarted && !state.isGameWon) {
            val pausedAt = pausedAtMs
            val startedAt = startTimestampMs
            if (pausedAt != null && startedAt != null) {
                val pausedDuration = (timeProvider() - pausedAt).coerceAtLeast(0L)
                startTimestampMs = startedAt + pausedDuration
                pausedAtMs = null
            }
            startTimerLoop()
        }
    }

    fun onCardClick(cardId: Int) {
        val currentState = _uiState.value
        if (currentState.isInputLocked || currentState.isGameWon || currentState.currentScreen != AppScreen.GAME) {
            return
        }

        val tappedCard = currentState.cards.firstOrNull { it.id == cardId } ?: return
        if (tappedCard.isFlipped || tappedCard.isMatched) {
            return
        }

        val now = timeProvider()
        val isFirstFlipOfGame = !currentState.hasStarted
        if (isFirstFlipOfGame) {
            startTimestampMs = now
            pausedAtMs = null
            startTimerLoop()
        }

        val updatedCardsAfterFlip = currentState.cards.map { card ->
            if (card.id == cardId) card.copy(isFlipped = true) else card
        }

        val previousCardId = firstFlippedCardId
        if (previousCardId == null) {
            firstFlippedCardId = cardId
            _uiState.update { state ->
                state.copy(
                    cards = updatedCardsAfterFlip,
                    hasStarted = true
                )
            }
            return
        }

        val firstCard = updatedCardsAfterFlip.firstOrNull { it.id == previousCardId } ?: run {
            firstFlippedCardId = cardId
            _uiState.update { it.copy(cards = updatedCardsAfterFlip, hasStarted = true) }
            return
        }

        val newMoves = currentState.moves + 1
        firstFlippedCardId = null

        if (firstCard.symbol == tappedCard.symbol) {
            val matchedCards = updatedCardsAfterFlip.map { card ->
                if (card.id == firstCard.id || card.id == tappedCard.id) {
                    card.copy(isFlipped = true, isMatched = true)
                } else {
                    card
                }
            }
            val newMatchedPairs = currentState.matchedPairs + 1
            val isWon = newMatchedPairs >= currentState.selectedDifficulty.pairCount

            if (isWon) {
                timerJob?.cancel()
                timerJob = null
                val finalDuration = calculateElapsedSeconds(now)
                val stars = calculateStars(currentState.selectedDifficulty.pairCount, newMoves)
                val candidateRecord = GameRecord(moves = newMoves, durationSeconds = finalDuration)
                val isNewRecord = recordStorage.saveIfBestRecord(
                    difficulty = currentState.selectedDifficulty,
                    candidate = candidateRecord
                )
                _uiState.update { state ->
                    state.copy(
                        cards = matchedCards,
                        moves = newMoves,
                        matchedPairs = newMatchedPairs,
                        elapsedSeconds = finalDuration,
                        hasStarted = true,
                        isGameWon = true,
                        isNewRecord = isNewRecord,
                        earnedStars = stars,
                        records = recordStorage.getAllRecords()
                    )
                }
            } else {
                _uiState.update { state ->
                    state.copy(
                        cards = matchedCards,
                        moves = newMoves,
                        matchedPairs = newMatchedPairs,
                        hasStarted = true
                    )
                }
            }
        } else {
            _uiState.update { state ->
                state.copy(
                    cards = updatedCardsAfterFlip,
                    moves = newMoves,
                    hasStarted = true,
                    isInputLocked = true
                )
            }
            mismatchJob?.cancel()
            mismatchJob = viewModelScope.launch {
                delay(MISMATCH_FLIP_DELAY_MS)
                _uiState.update { state ->
                    val resetCards = state.cards.map { card ->
                        if (card.id == firstCard.id || card.id == tappedCard.id) {
                            card.copy(isFlipped = false)
                        } else {
                            card
                        }
                    }
                    state.copy(
                        cards = resetCards,
                        isInputLocked = false
                    )
                }
            }
        }
    }

    private fun startTimerLoop() {
        if (timerJob?.isActive == true) return
        timerJob = viewModelScope.launch {
            while (true) {
                val state = _uiState.value
                if (state.isGameWon || state.currentScreen != AppScreen.GAME) {
                    break
                }
                val elapsed = calculateElapsedSeconds(timeProvider())
                if (elapsed != state.elapsedSeconds) {
                    _uiState.update { it.copy(elapsedSeconds = elapsed) }
                }
                delay(TIMER_TICK_MS)
            }
        }
    }

    private fun calculateElapsedSeconds(nowMs: Long): Int {
        val started = startTimestampMs ?: return 0
        return ((nowMs - started) / 1000L).toInt().coerceAtLeast(0)
    }

    private fun createShuffledDeck(pairCount: Int): List<CardItem> {
        val chosenSymbols = EMOJI_POOL.shuffled().take(pairCount)
        return (chosenSymbols + chosenSymbols)
            .shuffled()
            .mapIndexed { index, symbol ->
                CardItem(id = index, symbol = symbol)
            }
    }

    private fun cancelActiveJobs() {
        timerJob?.cancel()
        timerJob = null
        mismatchJob?.cancel()
        mismatchJob = null
    }

    override fun onCleared() {
        cancelActiveJobs()
        super.onCleared()
    }

    companion object {
        const val MISMATCH_FLIP_DELAY_MS = 800L
        private const val TIMER_TICK_MS = 200L

        private val EMOJI_POOL = listOf(
            "🍎", "🍌", "🍇", "🍓", "🍉", "🍒",
            "🥝", "🍍", "🐱", "🐶", "🐼", "🦊",
            "🐸", "🦁", "🦋", "🐢", "🌸", "⭐",
            "🎈", "🎯", "🚀", "🍀", "💎", "🧁"
        )
    }
}

class GameViewModelFactory(
    private val recordStorage: RecordStorage,
    private val timeProvider: () -> Long
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GameViewModel::class.java)) {
            return GameViewModel(
                recordStorage = recordStorage,
                timeProvider = timeProvider
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
