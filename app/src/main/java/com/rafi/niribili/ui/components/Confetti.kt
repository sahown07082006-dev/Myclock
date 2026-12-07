package com.rafi.niribili.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun ConfettiOverlay(active: Boolean, onFinished: () -> Unit = {}) {
    if (!active) return
    val progress = remember { Animatable(0f) }
    LaunchedEffect(active) {
        progress.snapTo(0f)
        progress.animateTo(1f, animationSpec = tween(2500))
        onFinished()
    }
    val particles = remember {
        List(80) {
            Triple(Random.nextFloat(), Random.nextFloat(), Random.nextInt(0, 5))
        }
    }
    val colors = listOf(Color(0xFFFFD54F), Color(0xFF42A5F5), Color(0xFF66BB6A), Color(0xFFEC407A), Color(0xFFAB47BC))
    Canvas(Modifier.fillMaxSize()) {
        val p = progress.value
        particles.forEach { (rx, ry, _) ->
            val x = rx * size.width
            val y = (ry + p * 1.5f) * size.height % size.height
            val alpha = (1f - p).coerceIn(0f, 1f)
            drawCircle(color = colors[(rx * 5).toInt() % colors.size].copy(alpha = alpha), radius = 6f, center = Offset(x, y))
        }
    }
}