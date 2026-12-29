package com.example.model

enum class AppScreen {
    HOME,
    GAME
}

enum class Difficulty(
    val storageKey: String,
    val columns: Int,
    val rows: Int
) {
    EASY(storageKey = "easy", columns = 3, rows = 4),
    MEDIUM(storageKey = "medium", columns = 4, rows = 4),
    HARD(storageKey = "hard", columns = 4, rows = 5);

    val totalCards: Int
        get() = columns * rows

    val pairCount: Int
        get() = totalCards / 2
}

data class CardItem(
    val id: Int,
    val symbol: String,
    val isFlipped: Boolean = false,
    val isMatched: Boolean = false
)

data class GameRecord(
    val moves: Int,
    val durationSeconds: Int
) {
    fun isBetterThan(currentBest: GameRecord?): Boolean {
        if (currentBest == null) return true
        return if (moves != currentBest.moves) {
            moves < currentBest.moves
        } else {
            durationSeconds < currentBest.durationSeconds
        }
    }
}

data class GameUiState(
    val currentScreen: AppScreen = AppScreen.HOME,
    val selectedDifficulty: Difficulty = Difficulty.EASY,
    val cards: List<CardItem> = emptyList(),
    val moves: Int = 0,
    val matchedPairs: Int = 0,
    val elapsedSeconds: Int = 0,
    val hasStarted: Boolean = false,
    val isInputLocked: Boolean = false,
    val isGameWon: Boolean = false,
    val isNewRecord: Boolean = false,
    val earnedStars: Int = 0,
    val records: Map<Difficulty, GameRecord> = emptyMap(),
    val showHowToPlayDialog: Boolean = false,
    val showResetRecordsDialog: Boolean = false,
    val darkThemeOverride: Boolean? = null
) {
    val totalPairs: Int
        get() = selectedDifficulty.pairCount
}

fun calculateStars(pairs: Int, moves: Int): Int = when {
    moves <= pairs + 3 -> 3
    moves <= pairs * 2 -> 2
    else -> 1
}
