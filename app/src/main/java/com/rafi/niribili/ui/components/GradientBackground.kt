package com.rafi.niribili.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color
import com.rafi.niribili.model.AppThemeOption

@Composable
fun GradientBackground(theme: AppThemeOption, content: @Composable () -> Unit) {
    val transition = rememberInfiniteTransition(label = "bg")
    val shift by transition.animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(12000, easing = LinearEasing), RepeatMode.Reverse),
        label = "shift"
    )
    val colors = theme.gradient
    val brush = Brush.verticalGradient(
        colors = colors.map { it.copy(alpha = 0.95f) },
        startY = shift * 200f
    )
    Box(Modifier.fillMaxSize().background(brush)) {
        // star dots for space theme
        if (theme.id == "space") {
            CanvasStars(shift)
        }
        content()
    }
}

@Composable
private fun CanvasStars(shift: Float) {
    androidx.compose.foundation.Canvas(modifier = androidx.compose.ui.Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val count = 60
        for (i in 0 until count) {
            val x = (i * 97.3f + shift * 30) % w
            val y = (i * 53.7f) % h
            val r = (i % 3 + 1).toFloat()
            drawCircle(color = Color.White.copy(alpha = 0.6f), radius = r, center = androidx.compose.ui.geometry.Offset(x, y))
        }
    }
}