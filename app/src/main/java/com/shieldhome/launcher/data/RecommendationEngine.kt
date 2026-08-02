package com.shieldhome.launcher.data

import android.content.Context
import com.shieldhome.launcher.AppInfo

class RecommendationEngine(private val context: Context) {
    private val usageManager = UsageManager(context)
    private val preferences = Preferences(context)

    fun getRecommendedApps(allApps: List<AppInfo>): List<AppInfo> {
        if (!usageManager.hasUsageStatsPermission()) {
            // Fallback to simple logic if permission not granted
            return getHeuristicRecommendations(allApps)
        }

        val frequentPackages = usageManager.getFrequentlyUsedApps()
        val favorites = preferences.getSelectedApps()

        // Filter out apps already in favorites
        val recommended = allApps.filter { app ->
            frequentPackages.contains(app.packageName) && !favorites.contains(app.packageName)
        }

        return if (recommended.isEmpty()) {
            getHeuristicRecommendations(allApps)
        } else {
            recommended
        }
    }

    private fun getHeuristicRecommendations(allApps: List<AppInfo>): List<AppInfo> {
        val favorites = preferences.getSelectedApps()
        // Simple heuristic: suggest media apps that aren't favorites
        val mediaKeywords = listOf("video", "movie", "tv", "player", "stream", "youtube", "netflix", "plex", "hulu", "disney")
        return allApps.filter { app ->
            !favorites.contains(app.packageName) &&
            mediaKeywords.any { app.name.contains(it, ignoreCase = true) || app.packageName.contains(it, ignoreCase = true) }
        }.take(5)
    }
    
    fun getSmartCollections(allApps: List<AppInfo>): Map<String, List<AppInfo>> {
        val collections = mutableMapOf<String, List<AppInfo>>()
        
        val mediaApps = allApps.filter { app ->
            val keywords = listOf("video", "movie", "tv", "player", "stream", "youtube", "netflix", "music")
            keywords.any { app.name.contains(it, ignoreCase = true) || app.packageName.contains(it, ignoreCase = true) }
        }
        if (mediaApps.isNotEmpty()) collections["Media"] = mediaApps

        val utilityApps = allApps.filter { app ->
            val keywords = listOf("settings", "file", "browser", "explorer", "tools", "manager")
            keywords.any { app.name.contains(it, ignoreCase = true) || app.packageName.contains(it, ignoreCase = true) }
        }
        if (utilityApps.isNotEmpty()) collections["Utilities"] = utilityApps

        return collections
    }
}
