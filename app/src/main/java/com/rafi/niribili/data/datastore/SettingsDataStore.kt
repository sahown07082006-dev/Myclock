package com.rafi.niribili.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.rafi.niribili.model.DarkMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsDataStore(private val context: Context) {
    private val themeKey = stringPreferencesKey("theme_id")
    private val darkModeKey = stringPreferencesKey("dark_mode")
    private val showQuotesKey = booleanPreferencesKey("show_quotes")
    private val onboardingKey = booleanPreferencesKey("onboarding_done")

    val themeId: Flow<String> = context.dataStore.data.map { it[themeKey] ?: "midnight" }
    val darkMode: Flow<DarkMode> = context.dataStore.data.map {
        when (it[darkModeKey]) {
            "light" -> DarkMode.LIGHT
            "dark" -> DarkMode.DARK
            else -> DarkMode.SYSTEM
        }
    }
    val showQuotes: Flow<Boolean> = context.dataStore.data.map { it[showQuotesKey] ?: true }
    val onboardingDone: Flow<Boolean> = context.dataStore.data.map { it[onboardingKey] ?: false }

    suspend fun setThemeId(id: String) = context.dataStore.edit { it[themeKey] = id }
    suspend fun setDarkMode(mode: DarkMode) = context.dataStore.edit {
        it[darkModeKey] = when (mode) {
            DarkMode.LIGHT -> "light"
            DarkMode.DARK -> "dark"
            DarkMode.SYSTEM -> "system"
        }
    }
    suspend fun setShowQuotes(v: Boolean) = context.dataStore.edit { it[showQuotesKey] = v }
    suspend fun setOnboardingDone(v: Boolean) = context.dataStore.edit { it[onboardingKey] = v }
}