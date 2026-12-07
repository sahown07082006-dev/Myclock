package com.rafi.niribili

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.rafi.niribili.data.repository.SettingsRepository
import com.rafi.niribili.model.AppThemes
import com.rafi.niribili.model.DarkMode
import com.rafi.niribili.ui.navigation.NiribiliNavGraph
import com.rafi.niribili.ui.theme.NiribiliTheme
import com.rafi.niribili.ui.theme.isDarkMode

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val app = application as NiribiliApp
        val settingsRepo = app.settingsRepository
        setContent {
            val themeId by settingsRepo.themeId.collectAsState(initial = "midnight")
            val darkMode by settingsRepo.darkMode.collectAsState(initial = DarkMode.SYSTEM)
            val systemDark = isSystemInDarkTheme()
            val dark = isDarkMode(darkMode, systemDark)
            val themeOption = AppThemes.byId(themeId)
            NiribiliTheme(themeOption = themeOption, dark = dark) {
                val navController = rememberNavController()
                NiribiliNavGraph(navController = navController, settingsRepository = settingsRepo)
            }
        }
    }
}