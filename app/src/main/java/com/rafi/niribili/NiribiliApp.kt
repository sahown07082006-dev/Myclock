package com.rafi.niribili

import android.app.Application
import androidx.room.Room
import com.rafi.niribili.data.datastore.SettingsDataStore
import com.rafi.niribili.data.db.AppDatabase
import com.rafi.niribili.data.repository.DistractionRepository
import com.rafi.niribili.data.repository.SessionRepository
import com.rafi.niribili.data.repository.SettingsRepository

class NiribiliApp : Application() {
    val database: AppDatabase by lazy {
        Room.databaseBuilder(this, AppDatabase::class.java, "niribili.db").build()
    }
    val sessionRepository: SessionRepository by lazy { SessionRepository(database.sessionDao()) }
    val distractionRepository: DistractionRepository by lazy { DistractionRepository(database.distractionLogDao()) }
    val settingsDataStore: SettingsDataStore by lazy { SettingsDataStore(this) }
    val settingsRepository: SettingsRepository by lazy { SettingsRepository(settingsDataStore) }
}