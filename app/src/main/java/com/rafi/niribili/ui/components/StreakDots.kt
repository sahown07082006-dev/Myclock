package com.rafi.niribili.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun StreakDots(filled: Int, total: Int = 7, modifier: Modifier = Modifier) {
    val accent = MaterialTheme.colorScheme.primary
    val empty = MaterialTheme.colorScheme.surfaceVariant
    Canvas(modifier = modifier.fillMaxWidth().height(40.dp)) {
        val count = total.coerceAtLeast(1)
        val gap = 8.dp.toPx()
        val r = (size.height / 2f) - 4.dp.toPx()
        val totalWidth = count * (2 * r * 2) + (count - 1) * gap
        var x = (size.width - totalWidth) / 2f + r
        for (i in 0 until count) {
            val color = if (i < filled) accent else empty
            drawCircle(color = color, radius = r, center = Offset(x, size.height / 2f))
            x += 2 * r * 2 + gap
        }
    }
}