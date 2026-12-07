package com.rafi.niribili.ui.screens.distraction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rafi.niribili.data.db.DistractionLog
import com.rafi.niribili.data.repository.DistractionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DistractionViewModel(private val repo: DistractionRepository) : ViewModel() {
    val logs: StateFlow<List<DistractionLog>> = repo.all()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun add(category: String, text: String) {
        viewModelScope.launch {
            repo.add(DistractionLog(timestamp = System.currentTimeMillis(), category = category, text = text))
        }
    }

    fun delete(log: DistractionLog) {
        viewModelScope.launch { repo.delete(log) }
    }
}