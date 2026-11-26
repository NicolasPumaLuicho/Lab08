package com.example.lab08.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = TurquesaClaro,
    secondary = TurquesaClaro,
    tertiary = Arena,
    background = TextoOscuro,
    surface = TextoOscuro
)

private val LightColorScheme = lightColorScheme(
    primary = TurquesaPrincipal,
    onPrimary = Color.White,
    primaryContainer = TurquesaClaro,
    onPrimaryContainer = TurquesaOscuro,
    secondary = TurquesaOscuro,
    onSecondary = Color.White,
    background = Arena,
    onBackground = TextoOscuro,
    surface = Color.White,
    onSurface = TextoOscuro
)

@Composable
fun Lab08Theme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
