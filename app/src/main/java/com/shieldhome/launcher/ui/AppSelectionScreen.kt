package com.shieldhome.launcher.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.tv.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shieldhome.launcher.MainViewModel

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun AppSelectionScreen(
    viewModel: MainViewModel,
    onFinished: () -> Unit
) {
    val apps = viewModel.installedApps
    val isLoading by viewModel.isLoading

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(48.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Select Your Apps",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )
            
            Button(onClick = onFinished) {
                Text("Continue to Home")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (isLoading && apps.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Loading...", color = Color.White)
            }
        } else {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                apps.forEach { app ->
                    val isFavorite = viewModel.isFavorite(app.packageName)
                    
                    Surface(
                        onClick = { viewModel.toggleFavorite(app.packageName) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        scale = ClickableSurfaceDefaults.scale(focusedScale = 1.02f),
                        colors = ClickableSurfaceDefaults.colors(
                            containerColor = if (isFavorite) Color.DarkGray else Color.Transparent,
                            focusedContainerColor = Color.White,
                            contentColor = if (isFavorite) Color.Green else Color.White,
                            focusedContentColor = Color.Black
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = isFavorite,
                                onCheckedChange = null
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(text = app.name, fontSize = 20.sp)
                        }
                    }
                }
            }
        }
    }
}
