package com.lumiz.editor.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

private val LumizDarkColorScheme = darkColorScheme(
    primary = AccentViolet,
    secondary = AccentCyan,
    tertiary = AccentViolet,
    background = SurfaceDark,
    surface = SurfaceLight,
    surfaceVariant = SurfaceLighter,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    error = ErrorRed,
)

@Composable
fun LumizTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LumizDarkColorScheme,
        typography = LumizTypography,
        content = content
    )
}
