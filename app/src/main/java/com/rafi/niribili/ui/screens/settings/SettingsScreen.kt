package com.rafi.niribili.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rafi.niribili.R
import com.rafi.niribili.data.repository.SettingsRepository
import com.rafi.niribili.model.AppThemes
import com.rafi.niribili.model.DarkMode
import com.rafi.niribili.ui.components.NiribiliCard
import com.rafi.niribili.ui.theme.Shapes

@Composable
fun SettingsScreen(navController: NavController, vm: SettingsViewModel, settingsRepository: SettingsRepository) {
    val themeId by vm.themeId.collectAsState()
    val darkMode by vm.darkMode.collectAsState()
    val showQuotes by vm.showQuotes.collectAsState()
    var showClear by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(stringResource(R.string.settings_title), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))

        NiribiliCard(Modifier.fillMaxWidth()) {
            Column {
                Text(stringResource(R.string.settings_theme), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(AppThemes.all) { t ->
                        Column(
                            Modifier
                                .clip(MaterialTheme.shapes.medium)
                                .clickable { vm.setTheme(t.id) }
                                .border(if (themeId == t.id) 2.dp else 1.dp, if (themeId == t.id) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline, MaterialTheme.shapes.medium)
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                Modifier
                                    .height(60.dp)
                                    .fillMaxWidth()
                                    .clip(MaterialTheme.shapes.small)
                                    .background(Brush.verticalGradient(t.gradient))
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(t.name, style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))
        NiribiliCard(Modifier.fillMaxWidth()) {
            Column {
                Text(stringResource(R.string.settings_dark_mode), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DarkMode.values().forEach { mode ->
                        val label = when (mode) {
                            DarkMode.SYSTEM -> stringResource(R.string.dark_system)
                            DarkMode.LIGHT -> stringResource(R.string.dark_light)
                            DarkMode.DARK -> stringResource(R.string.dark_dark)
                        }
                        TextButton(onClick = { vm.setDarkMode(mode) }) {
                            Text(label, color = if (darkMode == mode) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))
        NiribiliCard(Modifier.fillMaxWidth()) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(R.string.settings_show_quotes), Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                Switch(checked = showQuotes, onCheckedChange = { vm.setShowQuotes(it) })
            }
        }

        Spacer(Modifier.height(12.dp))
        NiribiliCard(Modifier.fillMaxWidth()) {
            TextButton(onClick = { showClear = true }) {
                Text(stringResource(R.string.settings_clear_data), color = MaterialTheme.colorScheme.error)
            }
        }

        Spacer(Modifier.height(12.dp))
        NiribiliCard(Modifier.fillMaxWidth()) {
            Column {
                Text(stringResource(R.string.settings_about), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(stringResource(R.string.settings_about_body), style = MaterialTheme.typography.bodyMedium)
            }
        }
    }

    if (showClear) {
        AlertDialog(
            onDismissRequest = { showClear = false },
            title = { Text(stringResource(R.string.settings_clear_confirm_title)) },
            text = { Text(stringResource(R.string.settings_clear_confirm_body)) },
            confirmButton = {
                TextButton(onClick = { vm.clearAll(); showClear = false }) { Text(stringResource(R.string.confirm)) }
            },
            dismissButton = { TextButton(onClick = { showClear = false }) { Text(stringResource(R.string.cancel)) } }
        )
    }
}