package com.rafi.niribili.ui.screens.badges

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rafi.niribili.data.repository.SessionRepository
import com.rafi.niribili.model.Badges
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class BadgesViewModel(private val repo: SessionRepository) : ViewModel() {
    val unlockedIds: StateFlow<Set<String>> = repo.allSessions().map { sessions ->
        val maxDur = sessions.filter { it.endTime != null }
            .maxOfOrNull { (it.endTime!! - it.startTime).coerceAtLeast(0L) } ?: 0L
        Badges.all.filter { maxDur >= it.requirementMillis }.map { it.id }.toSet()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())
}