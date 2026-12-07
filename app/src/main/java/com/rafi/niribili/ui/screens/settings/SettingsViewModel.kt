package com.rafi.niribili.ui.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rafi.niribili.data.repository.DistractionRepository
import com.rafi.niribili.data.repository.SessionRepository
import com.rafi.niribili.data.repository.SettingsRepository
import com.rafi.niribili.model.DarkMode
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val settings: SettingsRepository,
    private val sessions: SessionRepository,
    private val distractions: DistractionRepository
) : ViewModel() {
    val themeId: StateFlow<String> = settings.themeId.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "midnight")
    val darkMode: StateFlow<DarkMode> = settings.darkMode.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DarkMode.SYSTEM)
    val showQuotes: StateFlow<Boolean> = settings.showQuotes.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    fun setTheme(id: String) = viewModelScope.launch { settings.setThemeId(id) }
    fun setDarkMode(mode: DarkMode) = viewModelScope.launch { settings.setDarkMode(mode) }
    fun setShowQuotes(v: Boolean) = viewModelScope.launch { settings.setShowQuotes(v) }
    fun clearAll() = viewModelScope.launch { sessions.clearAll(); distractions.clearAll() }
}