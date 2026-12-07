package com.rafi.niribili.model

import androidx.compose.ui.graphics.Color

data class AppThemeOption(
    val id: String,
    val name: String,
    val gradient: List<Color>,
    val accent: Color
)

object AppThemes {
    val Midnight = AppThemeOption(
        "midnight", "রাত",
        listOf(Color(0xFF000000), Color(0xFF0A1929), Color(0xFF0D47A1)),
        Color(0xFF42A5F5)
    )
    val Dawn = AppThemeOption(
        "dawn", "ভোর",
        listOf(Color(0xFF1A0033), Color(0xFF6A1B9A), Color(0xFFFF6F00)),
        Color(0xFFFFAB40)
    )
    val Nature = AppThemeOption(
        "nature", "প্রকৃতি",
        listOf(Color(0xFF00261A), Color(0xFF004D40), Color(0xFF00897B)),
        Color(0xFF4DB6AC)
    )
    val Space = AppThemeOption(
        "space", "মহাকাশ",
        listOf(Color(0xFF0D001A), Color(0xFF2D1B69), Color(0xFF4A148C)),
        Color(0xFFCE93D8)
    )
    val Noon = AppThemeOption(
        "noon", "দুপুর",
        listOf(Color(0xFFE3F2FD), Color(0xFF90CAF9), Color(0xFF42A5F5)),
        Color(0xFF1976D2)
    )

    val all = listOf(Midnight, Dawn, Nature, Space, Noon)

    fun byId(id: String): AppThemeOption = all.firstOrNull { it.id == id } ?: Midnight
}

enum class DarkMode { SYSTEM, LIGHT, DARK }