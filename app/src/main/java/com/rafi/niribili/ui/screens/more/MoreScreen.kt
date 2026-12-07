package com.rafi.niribili.ui.screens.more

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rafi.niribili.R
import com.rafi.niribili.ui.navigation.Routes
import com.rafi.niribili.ui.components.NiribiliCard

@Composable
fun MoreScreen(navController: NavController) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(stringResource(R.string.more_title), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        NiribiliCard(Modifier.fillMaxWidth().clickableNav { navController.navigate(Routes.DISTRACTION) }) {
            Text(stringResource(R.string.more_distraction), style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(12.dp))
        NiribiliCard(Modifier.fillMaxWidth().clickableNav { navController.navigate(Routes.SETTINGS) }) {
            Text(stringResource(R.string.more_settings), style = MaterialTheme.typography.titleMedium)
        }
    }
}

// helper extension
private fun Modifier.clickableNav(onClick: () -> Unit): Modifier = this.then(
    androidx.compose.foundation.clickable { onClick() }
)