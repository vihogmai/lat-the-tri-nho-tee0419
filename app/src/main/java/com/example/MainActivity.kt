package com.example

import android.os.Bundle
import android.os.SystemClock
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.RecordStorage
import com.example.model.AppScreen
import com.example.ui.components.HowToPlayDialog
import com.example.ui.components.ResetRecordsDialog
import com.example.ui.components.WinDialog
import com.example.ui.screens.GameScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.LatTheTriNhoTheme
import com.example.viewmodel.GameViewModel
import com.example.viewmodel.GameViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MemoryGameApp()
        }
    }
}

@Composable
private fun MemoryGameApp() {
    val context = LocalContext.current
    val recordStorage = remember(context) { RecordStorage(context) }
    val factory = remember(recordStorage) {
        GameViewModelFactory(
            recordStorage = recordStorage,
            timeProvider = { SystemClock.elapsedRealtime() }
        )
    }
    val gameViewModel: GameViewModel = viewModel(factory = factory)
    val uiState by gameViewModel.uiState.collectAsStateWithLifecycle()

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner, gameViewModel) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE -> gameViewModel.onAppPaused()
                Lifecycle.Event.ON_RESUME -> gameViewModel.onAppResumed()
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    val systemDark = isSystemInDarkTheme()
    val useDarkTheme = uiState.darkThemeOverride ?: systemDark

    LatTheTriNhoTheme(darkTheme = useDarkTheme) {
        AnimatedContent(
            targetState = uiState.currentScreen,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "screen_transition"
        ) { screen ->
            when (screen) {
                AppScreen.HOME -> HomeScreen(
                    records = uiState.records,
                    isDarkTheme = useDarkTheme,
                    onSelectDifficulty = { difficulty -> gameViewModel.startGame(difficulty) },
                    onOpenHowToPlay = { gameViewModel.openHowToPlay() },
                    onRequestResetRecords = { gameViewModel.requestResetRecords() },
                    onToggleTheme = { gameViewModel.toggleDarkTheme(useDarkTheme) }
                )

                AppScreen.GAME -> GameScreen(
                    uiState = uiState,
                    isDarkTheme = useDarkTheme,
                    onCardClick = { cardId -> gameViewModel.onCardClick(cardId) },
                    onReplay = { gameViewModel.restartGame() },
                    onBackHome = { gameViewModel.goHome() },
                    onToggleTheme = { gameViewModel.toggleDarkTheme(useDarkTheme) }
                )
            }
        }

        if (uiState.showHowToPlayDialog) {
            HowToPlayDialog(onDismiss = { gameViewModel.closeHowToPlay() })
        }

        if (uiState.showResetRecordsDialog) {
            ResetRecordsDialog(
                onConfirm = { gameViewModel.confirmResetRecords() },
                onDismiss = { gameViewModel.dismissResetRecords() }
            )
        }

        if (uiState.isGameWon && uiState.currentScreen == AppScreen.GAME) {
            WinDialog(
                moves = uiState.moves,
                durationSeconds = uiState.elapsedSeconds,
                stars = uiState.earnedStars,
                isNewRecord = uiState.isNewRecord,
                onReplay = { gameViewModel.restartGame() },
                onGoHome = { gameViewModel.goHome() }
            )
        }
    }
}
