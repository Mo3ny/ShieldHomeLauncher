package com.shieldhome.launcher.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.tv.material3.*
import coil.compose.AsyncImage

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun ProfileSelector(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // AI Status Indicator
        Surface(
            onClick = { /* Privacy Info */ },
            shape = ClickableSurfaceDefaults.shape(CircleShape),
            modifier = Modifier.size(40.dp),
            colors = ClickableSurfaceDefaults.colors(
                containerColor = Color.DarkGray.copy(alpha = 0.5f),
                focusedContainerColor = Color.White,
                contentColor = Color.White,
                focusedContentColor = Color.Black
            )
        ) {
            // No Box needed here if Surface provides the scope or we just put content
            Text(
                text = "AI", 
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.wrapContentSize(Alignment.Center)
            )
        }

        Surface(
            onClick = { /* Switch Profile */ },
            shape = ClickableSurfaceDefaults.shape(CircleShape),
            scale = ClickableSurfaceDefaults.scale(focusedScale = 1.2f),
            modifier = Modifier.size(40.dp),
            colors = ClickableSurfaceDefaults.colors(
                containerColor = Color.DarkGray,
                focusedContainerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            AsyncImage(
                model = "https://i.pravatar.cc/150?u=shield",
                contentDescription = "Profile",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
