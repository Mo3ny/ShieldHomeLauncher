package com.shieldhome.launcher.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.tv.material3.*

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun AiVoiceSearch(
    isListening: Boolean,
    onMicClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onMicClick,
        shape = ClickableSurfaceDefaults.shape(RoundedCornerShape(50)),
        scale = ClickableSurfaceDefaults.scale(focusedScale = 1.2f),
        colors = ClickableSurfaceDefaults.colors(
            containerColor = if (isListening) MaterialTheme.colorScheme.primary else Color.DarkGray.copy(alpha = 0.5f),
            focusedContainerColor = MaterialTheme.colorScheme.primary
        ),
        modifier = modifier.size(56.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Mic,
                contentDescription = "Voice Search",
                tint = if (isListening) Color.Black else Color.White,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}
