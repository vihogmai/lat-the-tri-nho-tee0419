package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

@Immutable
data class GameColors(
    val cardBackTop: Color,
    val cardBackBottom: Color,
    val cardBackAccent: Color,
    val cardFace: Color,
    val cardFaceBorder: Color,
    val matchedAccent: Color,
    val matchedSurface: Color,
    val easyAccent: Color,
    val mediumAccent: Color,
    val hardAccent: Color,
    val starFilled: Color,
    val starGlow: Color
)

private val LightGameColors = GameColors(
    cardBackTop = CardBackTopLight,
    cardBackBottom = CardBackBottomLight,
    cardBackAccent = CardBackAccentLight,
    cardFace = CardSurfaceLight,
    cardFaceBorder = WarmOutlineLight,
    matchedAccent = MatchedEmeraldLight,
    matchedSurface = MatchedSurfaceLight,
    easyAccent = EasyAccentLight,
    mediumAccent = MediumAccentLight,
    hardAccent = HardAccentLight,
    starFilled = StarGold,
    starGlow = StarGoldGlow
)

private val DarkGameColors = GameColors(
    cardBackTop = CardBackTopDark,
    cardBackBottom = CardBackBottomDark,
    cardBackAccent = CardBackAccentDark,
    cardFace = CardSurfaceDark,
    cardFaceBorder = NightOutlineDark,
    matchedAccent = MatchedEmeraldDark,
    matchedSurface = MatchedSurfaceDark,
    easyAccent = EasyAccentDark,
    mediumAccent = MediumAccentDark,
    hardAccent = HardAccentDark,
    starFilled = StarGold,
    starGlow = StarGoldGlow
)

val LocalGameColors = staticCompositionLocalOf { LightGameColors }

private val DarkColorScheme = darkColorScheme(
    primary = TealPrimaryDark,
    onPrimary = TealOnPrimaryDark,
    primaryContainer = TealContainerDark,
    onPrimaryContainer = TealOnContainerDark,
    secondary = AmberSecondaryDark,
    onSecondary = AmberOnSecondaryDark,
    secondaryContainer = AmberContainerDark,
    onSecondaryContainer = AmberOnContainerDark,
    tertiary = CoralTertiaryDark,
    onTertiary = CoralOnTertiaryDark,
    tertiaryContainer = CoralContainerDark,
    onTertiaryContainer = CoralOnContainerDark,
    background = NightBackgroundDark,
    onBackground = CreamInkDark,
    surface = NightSurfaceDark,
    onSurface = CreamInkDark,
    surfaceContainerLowest = NightBackgroundDark,
    surfaceContainerLow = NightSurfaceDark,
    surfaceContainer = CardSurfaceDark,
    surfaceContainerHigh = NightSurfaceVariantDark,
    surfaceContainerHighest = Color(0xFF2B434A),
    surfaceVariant = NightSurfaceVariantDark,
    onSurfaceVariant = MutedInkDark,
    outline = NightOutlineDark,
    outlineVariant = NightOutlineVariantDark
)

private val LightColorScheme = lightColorScheme(
    primary = TealPrimaryLight,
    onPrimary = TealOnPrimaryLight,
    primaryContainer = TealContainerLight,
    onPrimaryContainer = TealOnContainerLight,
    secondary = AmberSecondaryLight,
    onSecondary = AmberOnSecondaryLight,
    secondaryContainer = AmberContainerLight,
    onSecondaryContainer = AmberOnContainerLight,
    tertiary = CoralTertiaryLight,
    onTertiary = CoralOnTertiaryLight,
    tertiaryContainer = CoralContainerLight,
    onTertiaryContainer = CoralOnContainerLight,
    background = CreamBackgroundLight,
    onBackground = CharcoalInkLight,
    surface = CreamSurfaceLight,
    onSurface = CharcoalInkLight,
    surfaceContainerLowest = CardSurfaceLight,
    surfaceContainerLow = CreamSurfaceLight,
    surfaceContainer = Color(0xFFFBF3E8),
    surfaceContainerHigh = WarmSurfaceVariantLight,
    surfaceContainerHighest = Color(0xFFEBDEC9),
    surfaceVariant = WarmSurfaceVariantLight,
    onSurfaceVariant = MutedInkLight,
    outline = WarmOutlineLight,
    outlineVariant = WarmOutlineVariantLight
)

val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun LatTheTriNhoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val gameColors = if (darkTheme) DarkGameColors else LightGameColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !darkTheme
                controller.isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(LocalGameColors provides gameColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = AppShapes,
            content = content
        )
    }
}
