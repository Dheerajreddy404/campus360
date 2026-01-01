package com.example.campus360.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

private val LightColorScheme = lightColorScheme(
    primary = CampusPrimary,
    onPrimary = Color.White,

    secondary = CampusSecondary,
    onSecondary = Color.White,

    background = CampusBackground,
    onBackground = TextPrimary,

    surface = CampusSurface,
    onSurface = TextPrimary
)

private val DarkColorScheme = darkColorScheme(
    primary = CampusPrimaryDark,
    onPrimary = Color.White,

    secondary = CampusSecondary,
    onSecondary = Color.White,

    background = CampusDarkBackground,
    onBackground = TextOnDark,

    surface = CampusDarkSurface,
    onSurface = TextOnDark
)

@Composable
fun Campus360Theme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        shapes = Shapes(
            medium = RoundedCornerShape(16.dp),
            large = RoundedCornerShape(24.dp)
        ),
        content = content
    )
}
