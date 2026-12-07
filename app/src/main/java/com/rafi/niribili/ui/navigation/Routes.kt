package com.rafi.niribili.ui.navigation

object Routes {
    const val SPLASH = "splash"
    const val ONBOARDING = "onboarding"
    const val HOME = "home"
    const val SUMMARY = "summary/{sessionId}"
    fun summary(id: Long) = "summary/$id"
    const val HISTORY = "history"
    const val STATS = "stats"
    const val BADGES = "badges"
    const val DISTRACTION = "distraction"
    const val SETTINGS = "settings"
    const val MORE = "more"
}