package com.mahila.shakti.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Brand colors — deep purple palette reflecting empowerment theme
val Purple10  = Color(0xFF26215C)
val Purple20  = Color(0xFF3C3489)
val Purple40  = Color(0xFF534AB7)
val Purple80  = Color(0xFFCAC4FF)
val Purple90  = Color(0xFFEDE7F6)

val Teal40    = Color(0xFF1D9E75)
val Teal80    = Color(0xFF9FE1CB)

val Coral40   = Color(0xFFD85A30)
val Coral80   = Color(0xFFF5C4B3)

val Green40   = Color(0xFF2E7D32)
val Green80   = Color(0xFFA5D6A7)

private val LightColorScheme = lightColorScheme(
    primary          = Purple40,
    onPrimary        = Color.White,
    primaryContainer = Purple90,
    onPrimaryContainer = Purple10,
    secondary        = Teal40,
    onSecondary      = Color.White,
    secondaryContainer = Teal80,
    onSecondaryContainer = Color(0xFF00513C),
    tertiary         = Coral40,
    onTertiary       = Color.White,
    tertiaryContainer = Coral80,
    onTertiaryContainer = Color(0xFF4A1B0C),
    background       = Color(0xFFFFFBFE),
    surface          = Color(0xFFFFFBFE),
    surfaceVariant   = Color(0xFFE7E0EC),
    error            = Color(0xFFB00020),
    onError          = Color.White,
)

private val DarkColorScheme = darkColorScheme(
    primary          = Purple80,
    onPrimary        = Purple20,
    primaryContainer = Purple40,
    onPrimaryContainer = Purple90,
    secondary        = Teal80,
    onSecondary      = Color(0xFF00513C),
    secondaryContainer = Teal40,
    onSecondaryContainer = Teal80,
    tertiary         = Coral80,
    onTertiary       = Color(0xFF4A1B0C),
    background       = Color(0xFF1C1B1F),
    surface          = Color(0xFF1C1B1F),
)

@Composable
fun MahilaShaktiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
