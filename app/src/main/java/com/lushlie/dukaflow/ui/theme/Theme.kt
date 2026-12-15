package com.lushlie.dukaflow.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = SageGreen,
    onPrimary = Color.White,
    primaryContainer = SageGreenLight,
    onPrimaryContainer = CharcoalDark,
    secondary = DustyBlue,
    onSecondary = Color.White,
    secondaryContainer = DustyBlueLight,
    onSecondaryContainer = CharcoalDark,
    background = CreamBg,
    surface = CreamSurface,
    onBackground = CharcoalText,
    onSurface = CharcoalText
)

private val DarkColorScheme = darkColorScheme(
    primary = SageGreen,
    onPrimary = CharcoalDark,
    primaryContainer = SageGreenDark,
    onPrimaryContainer = CreamBg,
    secondary = DustyBlue,
    onSecondary = CharcoalDark,
    background = CharcoalDark,
    surface = CharcoalText,
    onBackground = CreamBg,
    onSurface = CreamBg
)

@Composable
fun DukaflowTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
