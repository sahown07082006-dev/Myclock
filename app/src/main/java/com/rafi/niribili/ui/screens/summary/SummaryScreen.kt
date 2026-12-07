package com.rafi.niribili.ui.screens.summary

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rafi.niribili.R
import com.rafi.niribili.data.db.Session
import com.rafi.niribili.data.repository.SessionRepository
import com.rafi.niribili.ui.components.ConfettiOverlay
import com.rafi.niribili.ui.components.NiribiliCard
import com.rafi.niribili.util.BengaliDigits
import com.rafi.niribili.util.TimeUtils
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

@Composable
fun SummaryScreen(navController: NavController, sessionId: Long, repo: SessionRepository) {
    val context = LocalContext.current
    val sessionFlow = remember { repo.allSessions() } // fallback
    // fetch specific session
    var session by remember { mutableStateOf<Session?>(null) }
    var personalBest by remember { mutableStateOf<Long?>(null) }
    LaunchedEffect(sessionId) {
        session = repo.getById(sessionId)
        // personal best among other completed sessions
        val others = repo.allSessions().map { list ->
            list.filter { it.id != sessionId && it.endTime != null }
                .map { (it.endTime!! - it.startTime).coerceAtLeast(0L) }
        }
        // collect once
        personalBest = others.first().maxOrNull()
    }
    val s = session
    val duration = if (s?.endTime != null) (s.endTime!! - s.startTime).coerceAtLeast(0L) else 0L
    var confetti by remember { mutableStateOf(true) }

    Column(Modifier.fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(24.dp))
        Text(stringResource(R.string.summary_title), style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(20.dp))
        NiribiliCard(Modifier.fillMaxWidth()) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.summary_total), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(8.dp))
                Text(TimeUtils.formatDuration(duration), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(16.dp))
        NiribiliCard(Modifier.fillMaxWidth()) {
            Column {
                Text(stringResource(R.string.summary_personal_best), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                if (personalBest == null) {
                    Text(stringResource(R.string.summary_no_prev), style = MaterialTheme.typography.bodyMedium)
                } else {
                    val pb = personalBest!!
                    Text(TimeUtils.formatDuration(pb), style = MaterialTheme.typography.bodyLarge)
                    Spacer(Modifier.height(4.dp))
                    if (duration > pb) {
                        Text(stringResource(R.string.summary_new_record), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    } else if (duration >= pb) {
                        Text(stringResource(R.string.summary_compare_better))
                    } else {
                        Text(stringResource(R.string.summary_compare_less))
                    }
                }
            }
        }
        Spacer(Modifier.weight(1f))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = {
                    val txt = context.getString(R.string.summary_share_text, TimeUtils.formatDuration(duration))
                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, txt)
                    }
                    context.startActivity(Intent.createChooser(intent, null))
                },
                modifier = Modifier.weight(1f).height(52.dp)
            ) { Text(stringResource(R.string.share)) }
            Button(
                onClick = { navController.navigate(Routes.HOME) { popUpTo(Routes.HOME) { inclusive = true } } },
                modifier = Modifier.weight(1f).height(52.dp)
            ) { Text(stringResource(R.string.summary_done)) }
        }
    }
    ConfettiOverlay(active = confetti) { confetti = false }
}