package org.rtolibre.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.rtolibre.app.data.ThemeMode

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF1B4F72),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD6EAF8),
    onPrimaryContainer = Color(0xFF0B2538),
    secondary = Color(0xFFD35400),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFDEBD0),
    onSecondaryContainer = Color(0xFF512000),
    tertiary = Color(0xFF1E8449),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFD4EFDF),
    onTertiaryContainer = Color(0xFF0A361C),
    background = Color(0xFFF6F8FA),
    onBackground = Color(0xFF141B22),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF141B22),
    surfaceVariant = Color(0xFFE9EEF3),
    onSurfaceVariant = Color(0xFF4A5568),
    error = Color(0xFFC0392B),
    onError = Color.White,
    errorContainer = Color(0xFFFADBD8),
    onErrorContainer = Color(0xFF5D120B),
    outline = Color(0xFFCBD5E1)
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF7FB3D5),
    onPrimary = Color(0xFF0B2538),
    primaryContainer = Color(0xFF153B55),
    onPrimaryContainer = Color(0xFFD6EAF8),
    secondary = Color(0xFFF39C12),
    onSecondary = Color(0xFF3E1D00),
    secondaryContainer = Color(0xFF5A3100),
    onSecondaryContainer = Color(0xFFFDEBD0),
    tertiary = Color(0xFF58D68D),
    onTertiary = Color(0xFF083019),
    tertiaryContainer = Color(0xFF145A32),
    onTertiaryContainer = Color(0xFFD4EFDF),
    background = Color(0xFF0E141B),
    onBackground = Color(0xFFE6EDF3),
    surface = Color(0xFF161F29),
    onSurface = Color(0xFFE6EDF3),
    surfaceVariant = Color(0xFF222E3C),
    onSurfaceVariant = Color(0xFF9FB0C3),
    error = Color(0xFFEC7063),
    onError = Color(0xFF4A0D07),
    errorContainer = Color(0xFF641E16),
    onErrorContainer = Color(0xFFFADBD8),
    outline = Color(0xFF334155)
)

private val AppTypography = Typography(
    headlineSmall = TextStyle(
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 28.sp
    ),
    titleLarge = TextStyle(
        fontSize = 19.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 25.sp
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 22.sp
    ),
    bodyLarge = TextStyle(
        fontSize = 15.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 22.sp
    ),
    bodyMedium = TextStyle(
        fontSize = 13.5.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 19.sp
    ),
    labelLarge = TextStyle(
        fontSize = 13.sp,
        fontWeight = FontWeight.SemiBold
    ),
    labelMedium = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium
    )
)

@Composable
fun RTOLibreTheme(
    themeMode: ThemeMode,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = AppTypography,
        content = content
    )
}
