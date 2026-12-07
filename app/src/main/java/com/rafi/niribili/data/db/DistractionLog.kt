package com.rafi.niribili.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "distraction_logs")
data class DistractionLog(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long,
    val category: String,
    val text: String
)