package com.shieldhome.launcher.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.tv.material3.*

private val ShieldDarkColorScheme = darkColorScheme(
    primary = Color(0xFF76B900), // NVIDIA Green
    onPrimary = Color.Black,
    secondary = Color(0xFF2E2E2E),
    onSecondary = Color.White,
    background = Color(0xFF0F0F0F),
    surface = Color(0xFF1A1A1A),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF2B2B2B)
)

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun ShieldTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ShieldDarkColorScheme,
        typography = Typography(),
        content = content
    )
}
