package com.rafi.niribili.data.repository

import com.rafi.niribili.data.db.DistractionLog
import com.rafi.niribili.data.db.DistractionLogDao
import kotlinx.coroutines.flow.Flow

class DistractionRepository(private val dao: DistractionLogDao) {
    fun all(): Flow<List<DistractionLog>> = dao.getAll()
    suspend fun add(log: DistractionLog): Long = dao.insert(log)
    suspend fun delete(log: DistractionLog) = dao.delete(log)
    suspend fun clearAll() = dao.clearAll()
}