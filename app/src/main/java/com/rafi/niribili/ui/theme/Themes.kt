package com.rafi.niribili.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import com.rafi.niribili.model.AppThemeOption
import com.rafi.niribili.model.DarkMode

fun isDarkMode(darkMode: DarkMode, systemDark: Boolean): Boolean = when (darkMode) {
    DarkMode.LIGHT -> false
    DarkMode.DARK -> true
    DarkMode.SYSTEM -> systemDark
}

fun buildColorScheme(theme: AppThemeOption, dark: Boolean): ColorScheme {
    val accent = theme.accent
    return if (dark) {
        darkColorScheme(
            primary = accent,
            secondary = accent.copy(alpha = 0.7f),
            tertiary = Color(0xFFB0BEC5),
            background = Color(0xFF0B0F14),
            surface = Color(0xFF141A22),
            surfaceVariant = Color(0xFF1E2630),
            onPrimary = Color(0xFFFFFFFF),
            onSecondary = Color(0xFFFFFFFF),
            onBackground = Color(0xFFE8EAED),
            onSurface = Color(0xFFE8EAED),
            onSurfaceVariant = Color(0xFFB0B8C4),
            outline = Color(0xFF2A3340)
        )
    } else {
        lightColorScheme(
            primary = accent,
            secondary = accent.copy(alpha = 0.7f),
            tertiary = Color(0xFF546E7A),
            background = Color(0xFFF6F8FC),
            surface = Color(0xFFFFFFFF),
            surfaceVariant = Color(0xFFEEF2F7),
            onPrimary = Color(0xFFFFFFFF),
            onSecondary = Color(0xFFFFFFFF),
            onBackground = Color(0xFF1A1F27),
            onSurface = Color(0xFF1A1F27),
            onSurfaceVariant = Color(0xFF4A5563),
            outline = Color(0xFFD0D7E2)
        )
    }
}