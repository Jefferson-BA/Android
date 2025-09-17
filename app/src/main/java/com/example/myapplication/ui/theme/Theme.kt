package com.example.myapplication.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp

// Esquema de colores claro
private val LightColorScheme = lightColorScheme(
    primary = CelestePrimary,
    secondary = CelesteSecondary,
    tertiary = NeonCyan,
    background = BackgroundLight,
    surface = BackgroundLight,
    onPrimary = TextWhite,
    onSecondary = TextWhite,
    onTertiary = TextWhite,
    onBackground = TextBlack,
    onSurface = TextBlack,
)

// Esquema de colores oscuro
private val DarkColorScheme = darkColorScheme(
    primary = CelestePrimary,
    secondary = CelesteSecondary,
    tertiary = NeonCyan,
    background = BackgroundDark,
    surface = BackgroundDark,
    onPrimary = TextWhite,
    onSecondary = TextBlack,
    onTertiary = TextBlack,
    onBackground = TextWhite,
    onSurface = TextWhite,
)

// Estilo personalizado para botón neón
@Composable
fun neonButtonColors() = ButtonDefaults.buttonColors(
    containerColor = CelestePrimary
)

@Composable
fun neonButtonBorder() = BorderStroke(
    width = 2.dp,
    brush = Brush.horizontalGradient(
        colors = listOf(
            NeonCyan,
            NeonBlue,
            NeonTurquoise,
            NeonCyan
        )
    )
)

@Composable
fun neonButtonShape() = RoundedCornerShape(12.dp)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false, // Puedes cambiar esto según tus necesidades
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}