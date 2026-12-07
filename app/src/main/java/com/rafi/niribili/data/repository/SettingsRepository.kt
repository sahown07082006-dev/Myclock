package com.rafi.niribili.data.repository

import com.rafi.niribili.data.datastore.SettingsDataStore
import com.rafi.niribili.model.DarkMode
import kotlinx.coroutines.flow.Flow

class SettingsRepository(private val store: SettingsDataStore) {
    val themeId: Flow<String> = store.themeId
    val darkMode: Flow<DarkMode> = store.darkMode
    val showQuotes: Flow<Boolean> = store.showQuotes
    val onboardingDone: Flow<Boolean> = store.onboardingDone

    suspend fun setThemeId(id: String) = store.setThemeId(id)
    suspend fun setDarkMode(mode: DarkMode) = store.setDarkMode(mode)
    suspend fun setShowQuotes(v: Boolean) = store.setShowQuotes(v)
    suspend fun setOnboardingDone(v: Boolean) = store.setOnboardingDone(v)
}