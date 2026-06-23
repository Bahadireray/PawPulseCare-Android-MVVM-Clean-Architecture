package com.example.pawpulsecare.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ColorScheme = lightColorScheme(
    primary = Color(0xFF00897B),
    onPrimary = Color.White,
    secondary = Color(0xFFFF8A65),
    tertiary = Color(0xFF536DFE),
    background = Color(0xFFF6FAF8),
    surface = Color.White,
    error = Color(0xFFE53935)
)

@Composable
fun PawPulseCareTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColorScheme,
        typography = androidx.compose.material3.Typography(),
        content = content
    )
}
