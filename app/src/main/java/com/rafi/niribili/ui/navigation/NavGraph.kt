package com.rafi.niribili.ui.navigation

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.rafi.niribili.NiribiliApp
import com.rafi.niribili.ui.screens.badges.BadgesScreen
import com.rafi.niribili.ui.screens.badges.BadgesViewModel
import com.rafi.niribili.ui.screens.distraction.DistractionLogScreen
import com.rafi.niribili.ui.screens.distraction.DistractionViewModel
import com.rafi.niribili.ui.screens.history.HistoryScreen
import com.rafi.niribili.ui.screens.history.HistoryViewModel
import com.rafi.niribili.ui.screens.home.HomeScreen
import com.rafi.niribili.ui.screens.home.HomeViewModel
import com.rafi.niribili.ui.screens.more.MoreScreen
import com.rafi.niribili.ui.screens.onboarding.OnboardingScreen
import com.rafi.niribili.ui.screens.settings.SettingsScreen
import com.rafi.niribili.ui.screens.settings.SettingsViewModel
import com.rafi.niribili.ui.screens.splash.SplashScreen
import com.rafi.niribili.ui.screens.stats.StatsScreen
import com.rafi.niribili.ui.screens.stats.StatsViewModel
import com.rafi.niribili.ui.screens.summary.SummaryScreen

@Composable
fun NiribiliNavGraph(navController: NavHostController, settingsRepository: com.rafi.niribili.data.repository.SettingsRepository) {
    val app = LocalContext.current.applicationContext as NiribiliApp
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route
    val showBottom = currentRoute in listOf(Routes.HOME, Routes.HISTORY, Routes.STATS, Routes.BADGES, Routes.MORE)
    Scaffold(
        bottomBar = { if (showBottom) NiribiliBottomBar(navController) }
    ) { padding ->
        NavHost(navController = navController, startDestination = Routes.SPLASH, modifier = androidx.compose.foundation.layout.padding(padding)) {
            composable(Routes.SPLASH) {
                SplashScreen(navController, settingsRepository)
            }
            composable(Routes.ONBOARDING) {
                OnboardingScreen(navController, settingsRepository)
            }
            composable(Routes.HOME) {
                val vm: HomeViewModel = viewModel(factory = object : ViewModelProvider.Factory {
                    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return HomeViewModel(app.sessionRepository) as T
                    }
                })
                HomeScreen(navController, vm, app.settingsRepository)
            }
            composable(Routes.SUMMARY) { backStack ->
                val id = backStack.arguments?.getString("sessionId")?.toLongOrNull() ?: 0L
                SummaryScreen(navController, id, app.sessionRepository)
            }
            composable(Routes.HISTORY) {
                val vm: HistoryViewModel = viewModel(factory = object : ViewModelProvider.Factory {
                    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return HistoryViewModel(app.sessionRepository) as T
                    }
                })
                HistoryScreen(navController, vm)
            }
            composable(Routes.STATS) {
                val vm: StatsViewModel = viewModel(factory = object : ViewModelProvider.Factory {
                    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return StatsViewModel(app.sessionRepository) as T
                    }
                })
                StatsScreen(navController, vm)
            }
            composable(Routes.BADGES) {
                val vm: BadgesViewModel = viewModel(factory = object : ViewModelProvider.Factory {
                    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return BadgesViewModel(app.sessionRepository) as T
                    }
                })
                BadgesScreen(navController, vm)
            }
            composable(Routes.DISTRACTION) {
                val vm: DistractionViewModel = viewModel(factory = object : ViewModelProvider.Factory {
                    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return DistractionViewModel(app.distractionRepository) as T
                    }
                })
                DistractionLogScreen(navController, vm)
            }
            composable(Routes.SETTINGS) {
                val vm: SettingsViewModel = viewModel(factory = object : ViewModelProvider.Factory {
                    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return SettingsViewModel(app.settingsRepository, app.sessionRepository, app.distractionRepository) as T
                    }
                })
                SettingsScreen(navController, vm, app.settingsRepository)
            }
            composable(Routes.MORE) {
                MoreScreen(navController)
            }
        }
    }
}