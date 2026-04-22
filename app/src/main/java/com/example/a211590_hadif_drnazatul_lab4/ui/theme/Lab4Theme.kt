package com.example.a211590_hadif_drnazatul_lab4.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// ===== COLORS =====
val Green40 = Color(0xFF2E7D32)
val GreenGrey40 = Color(0xFF81C784)
val AccentGreen40 = Color(0xFF66BB6A)

val Green80 = Color(0xFFA5D6A7)
val GreenGrey80 = Color(0xFFC8E6C9)
val AccentGreen80 = Color(0xFFB9F6CA)

// ===== DARK THEME =====
private val DarkColorScheme = darkColorScheme(
    primary = Green80,
    secondary = GreenGrey80,
    tertiary = AccentGreen80,

    background = Color(0xFF0F172A),   // deep blue-grey (nice modern look)
    surface = Color(0xFF1E293B),

    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onTertiary = Color.Black,

    onBackground = Color.White,
    onSurface = Color.White
)

// ===== LIGHT THEME (NOT WHITE ANYMORE) =====
private val LightColorScheme = lightColorScheme(
    primary = Green40,
    secondary = GreenGrey40,
    tertiary = AccentGreen40,

    background = Color(0xFFE2E8F0),   // soft grey-blue (NOT white)
    surface = Color(0xFFF1F5F9),      // card color

    onPrimary = Color.White,
    onSecondary = Color.Black,
    onTertiary = Color.Black,

    onBackground = Color(0xFF0F172A), // dark text
    onSurface = Color(0xFF0F172A)
)

// ===== THEME FUNCTION =====
@Composable
fun Lab4Theme(
    darkTheme: Boolean = false, // 🔥 force this if you want always darker look
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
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