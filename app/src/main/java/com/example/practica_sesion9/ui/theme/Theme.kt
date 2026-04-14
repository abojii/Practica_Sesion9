package com.example.practica_sesion9.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    /*primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80*/
    primary = Color(0xFFFF8FAB),
    secondary = Color(0xFFF8BBD0),
    tertiary = Color(0xFFFFC2D1),
    background = Color(0xFF2B1E24),
    surface = Color(0xFF3A2931),
    onPrimary = Color(0xFF4A1020),
    onSecondary = Color(0xFF3A1A24),
    onTertiary = Color(0xFF4A1F2A),
    onBackground = Color(0xFFFFEAF0),
    onSurface = Color(0xFFFFEAF0)
)

private val LightColorScheme = lightColorScheme(
    /*primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40*/

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */

    primary = Color(0xFFFF6F91),
    secondary = Color(0xFFFFB3C6),
    tertiary = Color(0xFFFFD6E0),
    background = Color(0xFFFFF0F5),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color.White,
    onSecondary = Color(0xFF5A2A38),
    onTertiary = Color(0xFF5A2A38),
    onBackground = Color(0xFF3D1F2E),
    onSurface = Color(0xFF3D1F2E)
)

@Composable
fun Practica_sesion9Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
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

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}