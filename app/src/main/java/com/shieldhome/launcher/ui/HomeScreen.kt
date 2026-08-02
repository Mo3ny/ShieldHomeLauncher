package com.shieldhome.launcher.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.tv.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.shieldhome.launcher.MainViewModel
import com.shieldhome.launcher.data.MovieRepository
import com.shieldhome.launcher.data.MediaItem
import com.shieldhome.launcher.ui.components.AppCard
import com.shieldhome.launcher.ui.components.PosterCard
import com.shieldhome.launcher.ui.components.HeroBanner
import com.shieldhome.launcher.ui.components.ProfileSelector

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: MainViewModel) {
    val context = LocalContext.current
    val favoriteApps = viewModel.favoriteApps
    val selectedMediaItem = viewModel.selectedMediaItem
    
    val trendingMovies = remember { MovieRepository.getTrendingMovies() }
    val popularShows = remember { MovieRepository.getPopularShows() }
    val upNextItems = viewModel.upNextItems
    
    val firstItemFocusRequester = remember { FocusRequester() }

    BackHandler {
        firstItemFocusRequester.requestFocus()
    }

    LaunchedEffect(Unit) {
        if (favoriteApps.isNotEmpty()) {
            firstItemFocusRequester.requestFocus()
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 48.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            // Header with Profile
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 60.dp, vertical = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "SHIELD HOME",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    ProfileSelector()
                }
            }

            // Hero Banner - Reacts to focus
            item {
                HeroBanner(
                    item = selectedMediaItem,
                    onWatchNowClick = { viewModel.playMedia(context, it) },
                    modifier = Modifier.padding(horizontal = 60.dp)
                )
            }

            // Favorite Apps
            if (favoriteApps.isNotEmpty()) {
                item {
                    Column(
                        modifier = Modifier.padding(start = 60.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "My Apps",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            contentPadding = PaddingValues(end = 60.dp)
                        ) {
                            items(favoriteApps.size) { index ->
                                val app = favoriteApps[index]
                                AppCard(
                                    app = app,
                                    modifier = if (index == 0) Modifier.focusRequester(firstItemFocusRequester) else Modifier,
                                    onClick = {
                                        viewModel.launchApp(context, app.packageName)
                                    }
                                )
                            }
                        }
                    }
                }
            }

            // Up Next
            if (upNextItems.isNotEmpty()) {
                item {
                    MediaSection(
                        title = "Up Next", 
                        items = upNextItems,
                        onItemFocused = { viewModel.updateSelectedMedia(it) },
                        onItemClicked = { viewModel.playMedia(context, it) }
                    )
                }
            }

            // Trending Movies
            item {
                MediaSection(
                    title = "Trending Now", 
                    items = trendingMovies,
                    onItemFocused = { viewModel.updateSelectedMedia(it) },
                    onItemClicked = { viewModel.playMedia(context, it) }
                )
            }

            // Popular Shows
            if (popularShows.isNotEmpty()) {
                item {
                    MediaSection(
                        title = "Popular TV Shows", 
                        items = popularShows,
                        onItemFocused = { viewModel.updateSelectedMedia(it) },
                        onItemClicked = { viewModel.playMedia(context, it) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun MediaSection(
    title: String, 
    items: List<MediaItem>,
    onItemFocused: (MediaItem) -> Unit,
    onItemClicked: (MediaItem) -> Unit
) {
    Column(
        modifier = Modifier.padding(start = 60.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall
        )
        
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(end = 60.dp)
        ) {
            items(items.size) { index ->
                val item = items[index]
                PosterCard(
                    item = item,
                    onFocus = { onItemFocused(item) },
                    onClick = { onItemClicked(item) }
                )
            }
        }
    }
}
