package com.rafi.niribili.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import com.rafi.niribili.model.AppThemeOption

@Composable
fun NiribiliTheme(
    themeOption: AppThemeOption,
    dark: Boolean,
    content: @Composable () -> Unit
) {
    val scheme = buildColorScheme(themeOption, dark)
    MaterialTheme(
        colorScheme = scheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}