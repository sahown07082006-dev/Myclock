package com.rafi.niribili.data.repository

import com.rafi.niribili.data.db.Session
import com.rafi.niribili.data.db.SessionDao
import kotlinx.coroutines.flow.Flow

class SessionRepository(private val dao: SessionDao) {
    fun activeSession(): Flow<Session?> = dao.getActiveSession()
    fun allSessions(): Flow<List<Session>> = dao.getAllSessions()

    suspend fun startSession(): Long {
        // ensure no active session
        return dao.insert(Session(startTime = System.currentTimeMillis()))
    }

    suspend fun endSession(session: Session, note: String? = null): Session {
        val updated = session.copy(endTime = System.currentTimeMillis(), note = note ?: session.note)
        dao.update(updated)
        return updated
    }

    suspend fun delete(session: Session) = dao.delete(session)
    suspend fun restore(session: Session): Long = dao.insert(session.copy(id = 0))
    suspend fun clearAll() = dao.clearAll()
    suspend fun getById(id: Long): Session? = dao.getById(id)
}