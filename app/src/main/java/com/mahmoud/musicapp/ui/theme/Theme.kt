package com.mahmoud.musicapp.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp
import com.mahmoud.musicapp.R

private val DarkColorScheme = darkColorScheme(
    primary = 0xFF6750A4.toInt().toColor(),
    secondary = 0xFFCCC2DC.toInt().toColor(),
    tertiary = 0xFFD0BCFF.toInt().toColor(),
    surface = 0xFF1C1B1F.toInt().toColor(),
    background = 0xFF1C1B1F.toInt().toColor(),
    error = 0xFFFFB4AB.toInt().toColor(),
    onPrimary = 0xFFFFFFFF.toInt().toColor(),
    onSecondary = 0xFF312D3D.toInt().toColor(),
    onTertiary = 0xFF39297A.toInt().toColor(),
    onSurface = 0xFFE8E0E7.toInt().toColor(),
    onBackground = 0xFFE8E0E7.toInt().toColor(),
    onError = 0xFF410002.toInt().toColor()
)

private val LightColorScheme = lightColorScheme(
    primary = 0xFF6750A4.toInt().toColor(),
    secondary = 0xFF625B71.toInt().toColor(),
    tertiary = 0xFF7D5260.toInt().toColor(),
    surface = 0xFFFFFBFE.toInt().toColor(),
    background = 0xFFFFFBFE.toInt().toColor(),
    error = 0xFFBA1A1A.toInt().toColor(),
    onPrimary = 0xFFFFFFFF.toInt().toColor(),
    onSecondary = 0xFFFFFFFF.toInt().toColor(),
    onTertiary = 0xFFFFFFFF.toInt().toColor(),
    onSurface = 0xFF1C1B1F.toInt().toColor(),
    onBackground = 0xFF1C1B1F.toInt().toColor(),
    onError = 0xFFFFFFFF.toInt().toColor()
)

@Composable
fun MusicAppTheme(
    darkTheme: Boolean = androidx.compose.material3.isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(
            titleMedium = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Medium),
            bodyMedium = TextStyle(fontSize = 14.sp),
            bodySmall = TextStyle(fontSize = 12.sp)
        ),
        content = content
    )
}
