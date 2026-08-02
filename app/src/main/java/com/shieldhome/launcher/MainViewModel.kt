package com.shieldhome.launcher

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shieldhome.launcher.data.MediaItem
import com.shieldhome.launcher.data.MovieRepository
import com.shieldhome.launcher.data.Preferences
import com.shieldhome.launcher.data.RecommendationEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainViewModel : ViewModel() {

    private var prefs: Preferences? = null
    private var recommendationEngine: RecommendationEngine? = null

    val installedApps = mutableStateListOf<AppInfo>()
    val favoriteApps = mutableStateListOf<AppInfo>()
    val recommendedApps = mutableStateListOf<AppInfo>()
    val smartCollections = mutableStateMapOf<String, List<AppInfo>>()
    val upNextItems = mutableStateListOf<MediaItem>()
    
    var selectedMediaItem by mutableStateOf<MediaItem?>(null)
        private set

    val isLoading = mutableStateOf(false)
    val isListening = mutableStateOf(false)
    val searchQuery = mutableStateOf("")

    fun init(context: Context) {
        if (prefs == null) {
            val appContext = context.applicationContext
            prefs = Preferences(appContext)
            recommendationEngine = RecommendationEngine(appContext)
            loadData(appContext)
        }
    }

    fun loadData(context: Context) {
        if (isLoading.value) return
        isLoading.value = true
        
        viewModelScope.launch {
            try {
                val apps = withContext(Dispatchers.IO) {
                    AppRepository.getInstalledApps(context.applicationContext)
                }
                
                installedApps.clear()
                installedApps.addAll(apps)
                
                upNextItems.clear()
                upNextItems.addAll(MovieRepository.getUpNext())
                
                // Set default selected item to first trending movie
                if (selectedMediaItem == null) {
                    val trending = MovieRepository.getTrendingMovies()
                    if (trending.isNotEmpty()) {
                        selectedMediaItem = trending.first()
                    }
                }

                refreshFavorites()
                refreshRecommendations()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                isLoading.value = false
            }
        }
    }

    fun updateSelectedMedia(item: MediaItem) {
        selectedMediaItem = item
    }

    fun refreshFavorites() {
        val p = prefs ?: return
        val favPackageNames = p.getSelectedApps()
        favoriteApps.clear()
        favoriteApps.addAll(installedApps.filter { favPackageNames.contains(it.packageName) })
    }

    private fun refreshRecommendations() {
        val engine = recommendationEngine ?: return
        recommendedApps.clear()
        recommendedApps.addAll(engine.getRecommendedApps(installedApps))
        
        smartCollections.clear()
        smartCollections.putAll(engine.getSmartCollections(installedApps))
    }

    fun toggleFavorite(packageName: String) {
        val p = prefs ?: return
        val current = p.getSelectedApps().toMutableSet()
        if (current.contains(packageName)) {
            current.remove(packageName)
        } else {
            current.add(packageName)
        }
        p.saveSelectedApps(current)
        refreshFavorites()
        refreshRecommendations()
    }

    fun isFavorite(packageName: String): Boolean {
        return prefs?.getSelectedApps()?.contains(packageName) ?: false
    }

    fun startVoiceSearch() {
        isListening.value = true
        viewModelScope.launch {
            delay(2000)
            isListening.value = false
            searchQuery.value = "Recommended Action Movies"
        }
    }

    fun launchApp(context: Context, packageName: String) {
        try {
            val intent = context.packageManager.getLaunchIntentForPackage(packageName)
            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
            } else {
                Toast.makeText(context, "App not found", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "Failed to launch app", Toast.LENGTH_SHORT).show()
        }
    }

    fun playMedia(context: Context, item: MediaItem) {
        Toast.makeText(context, "Playing: ${item.title}", Toast.LENGTH_LONG).show()
        // This is where you'd integrate with a real video player (Exoplayer, etc.)
        // For now, it just shows a toast confirmation
    }
}
