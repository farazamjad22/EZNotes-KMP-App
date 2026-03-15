package com.eznotes.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFFB8860B),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFFE0A0),
    onPrimaryContainer = Color(0xFF3E2D00),
    secondary = Color(0xFF6F5B3E),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFBDEBC),
    onSecondaryContainer = Color(0xFF271904),
    tertiary = Color(0xFF516440),
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFFFFBF5),
    onBackground = Color(0xFF1E1B16),
    surface = Color(0xFFFFFBF5),
    onSurface = Color(0xFF1E1B16),
    surfaceVariant = Color(0xFFF0E0C8),
    onSurfaceVariant = Color(0xFF4F4539),
    error = Color(0xFFBA1A1A),
    outline = Color(0xFF817567),
)

@Composable
fun EZNotesTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}
