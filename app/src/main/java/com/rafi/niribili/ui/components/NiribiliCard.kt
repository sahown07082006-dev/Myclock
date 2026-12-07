package com.rafi.niribili.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

@Composable
fun NiribiliCard(
    modifier: Modifier = Modifier,
    corner: Dp = 28.dp,
    content: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(corner)
    val surface = MaterialTheme.colorScheme.surface.copy(alpha = 0.75f)
    val border = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
    Box(
        modifier = modifier
            .clip(shape)
            .background(surface)
            .border(1.dp, border, shape)
            .padding(20.dp)
    ) {
        content()
    }
}

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    corner: Dp = 28.dp,
    content: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(corner)
    val surface = MaterialTheme.colorScheme.surface.copy(alpha = 0.55f)
    Box(
        modifier = modifier
            .clip(shape)
            .background(surface)
            .border(1.dp, Color.White.copy(alpha = 0.15f), shape)
            .padding(20.dp)
    ) { content() }
}