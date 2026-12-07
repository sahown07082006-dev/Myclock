package com.rafi.niribili.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun AnimatedNumberText(value: String, modifier: androidx.compose.ui.Modifier = androidx.compose.ui.Modifier) {
    AnimatedContent(
        targetState = value,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "num"
    ) { v ->
        Text(v, modifier = modifier, style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Bold), fontSize = 40.sp)
    }
}