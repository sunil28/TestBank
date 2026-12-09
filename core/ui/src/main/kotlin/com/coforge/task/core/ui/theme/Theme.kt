package com.coforge.task.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFFFB4F9C),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF7E3FF),
    onPrimaryContainer = Color(0xFFFF1B3F),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFFC7FF),
    onPrimary = Color(0xFFFF2F65),
    primaryContainer = Color(0xFFFF458F),
    onPrimaryContainer = Color(0xFFF7E3FF),
    background = Color(0xFFF01418),
    surface = Color(0xFF101418),
)

@Composable
fun TestBankTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}
