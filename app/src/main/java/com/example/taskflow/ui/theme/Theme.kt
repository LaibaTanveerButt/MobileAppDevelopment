package com.example.taskflow.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DribbbleColorScheme = darkColorScheme(
    primary = RoyalIndigoPrimary,
    onPrimary = CrispWhiteText,
    primaryContainer = GlassySurfaceCard,
    onPrimaryContainer = CrispWhiteText,
    secondary = CoralOrangeSecondary,
    onSecondary = CrispWhiteText,
    background = DeepVelvetBackdrop,
    onBackground = CrispWhiteText,
    surface = GlassySurfaceCard,
    onSurface = CrispWhiteText,
    surfaceVariant = GlassySurfaceCard,
    onSurfaceVariant = HighVisibilityLabel, // 🌟 FIXED: Changes labels from faint gray to bright readable silver-white
    outline = RoyalIndigoPrimary
)

@Composable
fun TaskFlowTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DribbbleColorScheme,
        typography = Typography,
        content = content
    )
}
