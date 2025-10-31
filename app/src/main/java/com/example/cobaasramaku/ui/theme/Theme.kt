package com.example.cobaasramaku.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

//warna utama asramaku (resmi)
val LightYellow = Color(0xFFFFEED1)
val DarkTeal = Color(0xFF2E666E)
val LightTeal = Color(0xFF99CAC4)
val DarkYellow = Color(0xFFF6D1A4)

//warna tambahan (untuk dark mode)
val DarkModeBackground = Color(0xFF1A1A1A)
val DarkModeSurface = Color(0xFF2A2A2A)
val DarkModeLightTeal = Color(0xFFB3DDD8)
val DarkModeText = Color(0xFFE8E8E8)

//light mode
private val LightColorScheme = lightColorScheme(
    primary = DarkTeal,
    onPrimary = Color.White,
    primaryContainer = LightTeal,
    onPrimaryContainer = DarkTeal,
    secondary = LightYellow,
    onSecondary = DarkTeal,
    secondaryContainer = LightTeal.copy(alpha = 0.3f),
    onSecondaryContainer = DarkTeal,
    tertiary = LightTeal,
    onTertiary = DarkTeal,
    tertiaryContainer = DarkYellow,
    onTertiaryContainer = DarkTeal,
    background = LightYellow,
    onBackground = DarkTeal,
    surface = Color.White,
    onSurface = DarkTeal,
    surfaceVariant = LightYellow.copy(alpha = 0.5f),
    onSurfaceVariant = DarkTeal,
    outline = DarkTeal.copy(alpha = 0.5f),
    outlineVariant = LightTeal.copy(alpha = 0.5f),
    error = Color(0xFFBA1A1A),
    onError = Color.White,
)

//dark color
private val DarkColorScheme = darkColorScheme(
    primary = LightTeal,
    onPrimary = Color.Black,
    primaryContainer = DarkTeal,
    onPrimaryContainer = LightTeal,
    secondary = DarkModeLightTeal,
    onSecondary = Color.Black,
    secondaryContainer = DarkTeal.copy(alpha = 0.5f),
    onSecondaryContainer = DarkModeLightTeal,
    tertiary = DarkModeLightTeal,
    onTertiary = Color.Black,
    tertiaryContainer = DarkYellow.copy(alpha = 0.3f),
    onTertiaryContainer = DarkModeText,
    background = DarkModeBackground,
    onBackground = DarkModeText,
    surface = DarkModeSurface,
    onSurface = DarkModeText,
    surfaceVariant = Color(0xFF3A3A3A),
    onSurfaceVariant = DarkModeLightTeal,
    outline = LightTeal.copy(alpha = 0.7f),
    outlineVariant = LightTeal.copy(alpha = 0.3f),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
)


@Composable
fun CobaAsramakuTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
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

@Composable
fun AsramaKuThemeLight(content: @Composable () -> Unit) {
    CobaAsramakuTheme (darkTheme = false, content = content)
}

@Composable
fun AsramaKuThemeDark(content: @Composable () -> Unit) {
    CobaAsramakuTheme (darkTheme = true, content = content)
}