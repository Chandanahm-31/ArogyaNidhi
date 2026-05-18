package com.arogyasnidhi.app.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = ArogyaAccentTeal,
    onPrimary = ArogyaDeepBlue,
    primaryContainer = ArogyaMidBlue,
    onPrimaryContainer = TextOnDark,
    secondary = ArogyaAccentBlue,
    onSecondary = ArogyaDeepBlue,
    secondaryContainer = SurfaceCard,
    onSecondaryContainer = TextOnDark,
    tertiary = ArogyaGold,
    onTertiary = ArogyaDeepBlue,
    background = ArogyaDeepBlue,
    onBackground = TextOnDark,
    surface = SurfaceMid,
    onSurface = TextOnDark,
    surfaceVariant = SurfaceCard,
    onSurfaceVariant = TextOnDarkSecondary,
    error = ErrorRed,
    outline = GlassBorder,
    inverseSurface = SurfaceLight,
    inverseOnSurface = TextPrimary
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF1A6B5A),
    onPrimary = SurfaceWhite,
    primaryContainer = Color(0xFFB8F0E6),
    onPrimaryContainer = Color(0xFF003329),
    secondary = Color(0xFF1A4FA0),
    onSecondary = SurfaceWhite,
    secondaryContainer = Color(0xFFD9E4FF),
    onSecondaryContainer = Color(0xFF001451),
    tertiary = Color(0xFFB45309),
    onTertiary = SurfaceWhite,
    background = SurfaceWhite,
    onBackground = TextPrimary,
    surface = SurfaceLight,
    onSurface = TextPrimary,
    surfaceVariant = Color(0xFFE8EFF8),
    onSurfaceVariant = TextSecondary,
    error = ErrorRed,
    outline = Color(0xFFCBD5E1)
)

val LocalDarkTheme = staticCompositionLocalOf { false }

@Composable
fun ArogyaNidhiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    CompositionLocalProvider(LocalDarkTheme provides darkTheme) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ArogyaTypography,
            shapes = ArogyaShapes,
            content = content
        )
    }
}