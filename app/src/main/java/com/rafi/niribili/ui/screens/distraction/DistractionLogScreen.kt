package com.rafi.niribili.ui.screens.distraction

import com.rafi.niribili.util.BengaliDigits
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rafi.niribili.R
import com.rafi.niribili.ui.components.EmptyState
import com.rafi.niribili.ui.components.NiribiliCard

val categories = listOf(
    "youtube" to R.string.cat_youtube,
    "game" to R.string.cat_game,
    "social" to R.string.cat_social,
    "facebook" to R.string.cat_facebook,
    "other" to R.string.cat_other
)

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun DistractionLogScreen(navController: NavController, vm: DistractionViewModel) {
    val logs by vm.logs.collectAsState()
    var text by remember { mutableStateOf("") }
    var selectedCat by remember { mutableStateOf("youtube") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(stringResource(R.string.distraction_title), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        NiribiliCard(Modifier.fillMaxWidth()) {
            Column {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text(stringResource(R.string.distraction_hint)) },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                Text(stringResource(R.string.distraction_category), style = MaterialTheme.typography.labelMedium)
                FlowRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    categories.forEach { (key, res) ->
                        FilterChip(selected = selectedCat == key, onClick = { selectedCat = key }, label = { Text(stringResource(res)) })
                    }
                }
                Spacer(Modifier.height(8.dp))
                TextButton(onClick = {
                    if (text.isNotBlank()) {
                        vm.add(selectedCat, text.trim())
                        text = ""
                    }
                }) { Text(stringResource(R.string.distraction_add)) }
            }
        }
        Spacer(Modifier.height(12.dp))
        if (logs.isEmpty()) {
            EmptyState(stringResource(R.string.distraction_empty_title), stringResource(R.string.distraction_empty_body))
        } else {
            NiribiliCard(Modifier.fillMaxWidth()) {
                Column {
                    Text(stringResource(R.string.distraction_summary_title), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    categories.forEach { (key, res) ->
                        val c = logs.count { it.category == key }
                        if (c > 0) Text("${stringResource(res)}: ${BengaliDigits.convert(c)}")
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(logs, key = { it.id }) { log ->
                    NiribiliCard(Modifier.fillMaxWidth()) {
                        Column {
                            val catName = categories.firstOrNull { it.first == log.category }?.second ?: R.string.cat_other
                            Text(stringResource(catName), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                            Text(log.text, style = MaterialTheme.typography.bodyMedium)
                            Text(SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date(log.timestamp)), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}