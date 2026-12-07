package com.rafi.niribili.ui.screens.stats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rafi.niribili.R
import com.rafi.niribili.ui.components.BarChart
import com.rafi.niribili.ui.components.EmptyState
import com.rafi.niribili.ui.components.NiribiliCard
import com.rafi.niribili.ui.components.StreakDots
import com.rafi.niribili.util.BengaliDigits
import com.rafi.niribili.util.TimeUtils

@Composable
fun StatsScreen(navController: NavController, vm: StatsViewModel) {
    val stats by vm.stats.collectAsState()
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(stringResource(R.string.stats_title), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        if (stats.count == 0) {
            EmptyState(stringResource(R.string.stats_empty_title), stringResource(R.string.stats_empty_body))
        } else {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard(stringResource(R.string.stats_total), TimeUtils.formatShort(stats.totalMillis), Modifier.weight(1f))
                StatCard(stringResource(R.string.stats_longest), TimeUtils.formatShort(stats.longestMillis), Modifier.weight(1f))
            }
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard(stringResource(R.string.stats_average), TimeUtils.formatShort(stats.averageMillis), Modifier.weight(1f))
                StatCard(stringResource(R.string.stats_count), BengaliDigits.convert(stats.count), Modifier.weight(1f))
            }
            Spacer(Modifier.height(16.dp))
            NiribiliCard(Modifier.fillMaxWidth()) {
                Column {
                    Text(stringResource(R.string.stats_weekly), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    BarChart(values = stats.weekly.map { it.toFloat().coerceAtLeast(0f) })
                }
            }
            Spacer(Modifier.height(16.dp))
            NiribiliCard(Modifier.fillMaxWidth()) {
                Column {
                    Text(stringResource(R.string.stats_streak), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("${BengaliDigits.convert(stats.streakDays)} দিন", style = MaterialTheme.typography.headlineSmall)
                    Spacer(Modifier.height(8.dp))
                    StreakDots(filled = stats.streakDays.coerceAtMost(7))
                }
            }
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    NiribiliCard(modifier) {
        Column {
            Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(4.dp))
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
    }
}