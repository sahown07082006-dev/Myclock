package com.rafi.niribili.ui.screens.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.rafi.niribili.R
import com.rafi.niribili.data.repository.SettingsRepository
import com.rafi.niribili.ui.navigation.Routes
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController, settingsRepository: SettingsRepository) {
    val onboardingDone by settingsRepository.onboardingDone.collectAsState(initial = false)
    val alpha = Animatable(0f)
    LaunchedEffect(Unit) {
        alpha.animateTo(1f, tween(800))
        delay(1200)
        if (onboardingDone) navController.navigate(Routes.HOME) { popUpTo(Routes.SPLASH) { inclusive = true } }
        else navController.navigate(Routes.ONBOARDING) { popUpTo(Routes.SPLASH) { inclusive = true } }
    }
    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background), contentAlignment = Alignment.Center) {
        Text(stringResource(R.string.app_name), style = MaterialTheme.typography.displayLarge, modifier = Modifier.alpha(alpha.value), color = MaterialTheme.colorScheme.primary)
    }
}