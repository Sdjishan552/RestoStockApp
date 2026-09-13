package com.restostock.inventory.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = GreenPrimary,
    onPrimary = SurfaceWhite,
    primaryContainer = GreenContainer,
    background = Background,
    surface = SurfaceWhite,
    error = RedDanger
)

private val DarkColors = darkColorScheme(
    primary = GreenContainer,
    onPrimary = GreenPrimaryDark,
    primaryContainer = GreenPrimaryDark,
    error = RedDanger
)

@Composable
fun RestoStockTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        typography = AppTypography,
        content = content
    )
}
