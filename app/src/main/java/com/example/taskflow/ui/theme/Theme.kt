package com.example.taskflow.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = FocusBluePrimary,
    background = FocusBackground,
    surface = FocusCardBg
)

private val LightColorScheme = lightColorScheme(
    primary = FocusBluePrimary,
    background = FocusBackground,
    surface = FocusCardBg

    /* Other default colors to override if needed */
)

@Composable
fun TaskFlowTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Selects your custom dark blue palette or white layout cleanly based on system dark mode
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window

            // 🛠️ The modern, stable way to set status bar background colors
            window.statusBarColor = colorScheme.primary.toArgb()

            // 💡 This replaces the deprecated Java method for light/dark status bar text icons
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

