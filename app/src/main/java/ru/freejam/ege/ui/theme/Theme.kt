package ru.freejam.ege.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/** User-selectable theme. SYSTEM follows the device; LIGHT/DARK override it. */
enum class ThemeMode { SYSTEM, LIGHT, DARK }

// FreeJam brand palette (dark is the reference; light is its counterpart).
private val DarkColors = darkColorScheme(
    primary = Color(0xFF3B82F6),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFF8B5CF6),
    tertiary = Color(0xFFF472B6),
    background = Color(0xFF0F1115),
    onBackground = Color(0xFFFFFFFF),
    surface = Color(0xFF181B22),
    onSurface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFF212530),
    onSurfaceVariant = Color(0xFF9CA3AF),
    outline = Color(0xFF2D323E),
    error = Color(0xFFFF6B6B),
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF2563EB),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFF7C3AED),
    tertiary = Color(0xFFDB2777),
    background = Color(0xFFF7F8FA),
    onBackground = Color(0xFF111318),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF111318),
    surfaceVariant = Color(0xFFEEF0F4),
    onSurfaceVariant = Color(0xFF5B6270),
    outline = Color(0xFFD5D9E2),
    error = Color(0xFFD64545),
)

@Composable
fun EgeTheme(mode: ThemeMode, content: @Composable () -> Unit) {
    val dark = when (mode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    MaterialTheme(
        colorScheme = if (dark) DarkColors else LightColors,
        content = content,
    )
}
