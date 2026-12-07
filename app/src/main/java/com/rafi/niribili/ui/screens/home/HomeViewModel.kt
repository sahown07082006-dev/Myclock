package com.rafi.niribili.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rafi.niribili.data.repository.SessionRepository
import com.rafi.niribili.data.db.Session
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(
    private val sessionRepository: SessionRepository
) : ViewModel() {
    val activeSession: StateFlow<Session?> = sessionRepository.activeSession()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    private val _now = MutableStateFlow(System.currentTimeMillis())
    val now: StateFlow<Long> = _now

    init {
        viewModelScope.launch {
            while (true) {
                _now.value = System.currentTimeMillis()
                delay(1000)
            }
        }
    }

    fun startSession() {
        viewModelScope.launch { sessionRepository.startSession() }
    }

    fun endSession(onDone: (Long) -> Unit) {
        viewModelScope.launch {
            val s = activeSession.value ?: return@launch
            val updated = sessionRepository.endSession(s)
            onDone(updated.id)
        }
    }
}