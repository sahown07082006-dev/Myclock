package com.rafi.niribili.ui.screens.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rafi.niribili.data.db.Session
import com.rafi.niribili.data.repository.SessionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HistoryViewModel(private val repo: SessionRepository) : ViewModel() {
    val sessions: StateFlow<List<Session>> = repo.allSessions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun delete(session: Session) {
        viewModelScope.launch { repo.delete(session) }
    }
    fun restore(session: Session) {
        viewModelScope.launch { repo.restore(session) }
    }
}