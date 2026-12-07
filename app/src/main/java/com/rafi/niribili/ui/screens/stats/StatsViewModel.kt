package com.rafi.niribili.ui.screens.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rafi.niribili.data.db.Session
import com.rafi.niribili.data.repository.SessionRepository
import com.rafi.niribili.util.TimeUtils
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class StatsData(
    val totalMillis: Long,
    val longestMillis: Long,
    val averageMillis: Long,
    val count: Int,
    val weekly: List<Long>,
    val streakDays: Int
)

class StatsViewModel(private val repo: SessionRepository) : ViewModel() {
    val stats: StateFlow<StatsData> = repo.allSessions().map { compute(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), StatsData(0, 0, 0, 0, List(7) { 0L }, 0))

    private fun compute(sessions: List<Session>): StatsData {
        val completed = sessions.filter { it.endTime != null }
        val durations = completed.map { (it.endTime!! - it.startTime).coerceAtLeast(0L) }
        val total = durations.sum()
        val longest = durations.maxOrNull() ?: 0L
        val avg = if (durations.isNotEmpty()) total / durations.size else 0L
        // weekly: last 7 days by day
        val nowDay = (System.currentTimeMillis() / TimeUtils.DAY).toInt()
        val weekly = MutableList(7) { 0L }
        for (s in completed) {
            val endDay = (s.endTime!! / TimeUtils.DAY).toInt()
            val idx = endDay - (nowDay - 6)
            if (idx in 0..6) {
                weekly[idx] += (s.endTime!! - s.startTime).coerceAtLeast(0L)
            }
        }
        // streak: consecutive days with a session ending, ending today or yesterday
        var streak = 0
        var day = nowDay
        val daysWithSession = completed.map { (it.endTime!! / TimeUtils.DAY).toInt() }.toSet()
        while (daysWithSession.contains(day) || (streak == 0 && daysWithSession.contains(day - 1) && day == nowDay)) {
            // simpler: count backwards
            break
        }
        // recompute streak properly
        streak = 0
        var d = nowDay
        if (!daysWithSession.contains(d)) d -= 1
        while (daysWithSession.contains(d)) {
            streak += 1
            d -= 1
        }
        return StatsData(total, longest, avg, completed.size, weekly, streak)
    }
}