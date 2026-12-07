package com.rafi.niribili.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DistractionLogDao {
    @Query("SELECT * FROM distraction_logs ORDER BY timestamp DESC")
    fun getAll(): Flow<List<DistractionLog>>

    @Insert
    suspend fun insert(log: DistractionLog): Long

    @Delete
    suspend fun delete(log: DistractionLog)

    @Query("DELETE FROM distraction_logs")
    suspend fun clearAll()
}