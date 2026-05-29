package com.example.madhumarga.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// 🍯 Honey Theme Colors


// 🌙 Dark Theme (optional)
private val DarkColorScheme = darkColorScheme(
    primary = DarkHoney,
    secondary = HoneyYellow,
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onPrimary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White
)

// ☀️ Light Theme (MAIN)
private val LightColorScheme = lightColorScheme(
    primary = HoneyYellow,
    secondary = DarkHoney,
    background = LightBg,
    surface = White,
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onBackground = Brown,
    onSurface = Brown
)

@Composable
fun MadhuMargaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(), // ❌ disable auto dark theme for consistency
    dynamicColor: Boolean = false, // ❌ disable dynamic color (important)
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}