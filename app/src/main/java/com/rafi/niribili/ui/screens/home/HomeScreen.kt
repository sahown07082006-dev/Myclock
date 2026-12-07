package com.rafi.niribili.ui.screens.home

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rafi.niribili.R
import com.rafi.niribili.data.repository.SettingsRepository
import com.rafi.niribili.model.AppThemes
import com.rafi.niribili.ui.components.GradientBackground
import com.rafi.niribili.ui.components.NiribiliCard
import com.rafi.niribili.ui.components.ProgressRing
import com.rafi.niribili.ui.navigation.Routes
import com.rafi.niribili.util.BengaliDigits
import com.rafi.niribili.util.Quotes
import com.rafi.niribili.util.TimeUtils

@Composable
fun HomeScreen(navController: NavController, vm: HomeViewModel, settingsRepository: SettingsRepository) {
    val active by vm.activeSession.collectAsState()
    val now by vm.now.collectAsState()
    val themeId by settingsRepository.themeId.collectAsState(initial = "midnight")
    val showQuotes by settingsRepository.showQuotes.collectAsState(initial = true)
    val theme = AppThemes.byId(themeId)
    val accent = theme.accent

    var showConfirm by remember { mutableStateOf(false) }

    GradientBackground(theme = theme) {
        Column(
            Modifier.fillMaxSize().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(12.dp))
            Text(
                if (active == null) stringResource(R.string.home_idle_title) else stringResource(R.string.home_running_title),
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(20.dp))

            val elapsed = if (active != null) TimeUtils.elapsed(active!!.startTime, now) else 0L
            val next = TimeUtils.nextMilestone(elapsed)
            val progress = if (next > 0) (elapsed.toFloat() / next.toFloat()).coerceIn(0f, 1f) else 0f
            val p = TimeUtils.parts(elapsed)

            ProgressRing(progress = progress, accent = accent) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Row {
                        TimeBlock(BengaliDigits.convert(p.days), stringResource(R.string.days))
                        TimeBlock(BengaliDigits.convert(p.hours), stringResource(R.string.hours))
                    }
                    Row {
                        TimeBlock(BengaliDigits.convert(p.minutes), stringResource(R.string.minutes))
                        TimeBlock(BengaliDigits.convert(p.seconds), stringResource(R.string.seconds))
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
            NiribiliCard(modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text(stringResource(R.string.home_milestone_label), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(
                        TimeUtils.formatShort(next),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    if (active != null) {
                        Spacer(Modifier.height(4.dp))
                        Text(TimeUtils.formatDuration(elapsed), style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            if (showQuotes) {
                Spacer(Modifier.height(12.dp))
                NiribiliCard(modifier = Modifier.fillMaxWidth()) {
                    Column {
                        Text(stringResource(R.string.home_quote_label), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(4.dp))
                        Text(Quotes.today(), style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }

            Spacer(Modifier.weight(1f))

            if (active == null) {
                Button(
                    onClick = { vm.startSession() },
                    modifier = Modifier.fillMaxWidth().height(56.dp)
                ) { Text(stringResource(R.string.home_start_button), fontWeight = FontWeight.Bold) }
            } else {
                Button(
                    onClick = { showConfirm = true },
                    modifier = Modifier.fillMaxWidth().height(56.dp)
                ) { Text(stringResource(R.string.home_end_button), fontWeight = FontWeight.Bold) }
            }
            Spacer(Modifier.height(8.dp))
        }
    }

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text(stringResource(R.string.home_confirm_end_title)) },
            text = { Text(stringResource(R.string.home_confirm_end_body)) },
            confirmButton = {
                TextButton(onClick = {
                    showConfirm = false
                    vm.endSession { id -> navController.navigate(Routes.summary(id)) }
                }) { Text(stringResource(R.string.confirm)) }
            },
            dismissButton = { TextButton(onClick = { showConfirm = false }) { Text(stringResource(R.string.cancel)) } }
        )
    }
}

@Composable
private fun TimeBlock(value: String, label: String) {
    Column(Modifier.padding(horizontal = 10.dp, vertical = 4.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold, color = Color.White)
        Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.8f))
    }
}