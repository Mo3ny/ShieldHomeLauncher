package com.shieldhome.launcher.data

import android.content.Context

class Preferences(context: Context) {

    private val prefs =
        context.getSharedPreferences("shield_home", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_SELECTED_APPS = "selected_apps"
    }

    fun saveSelectedApps(packageNames: Set<String>) {
        prefs.edit()
            .putStringSet(KEY_SELECTED_APPS, packageNames)
            .apply()
    }

    fun getSelectedApps(): Set<String> {
        return prefs.getStringSet(KEY_SELECTED_APPS, emptySet()) ?: emptySet()
    }

    fun hasSelectedApps(): Boolean {
        return getSelectedApps().isNotEmpty()
    }

    fun clearSelectedApps() {
        prefs.edit()
            .remove(KEY_SELECTED_APPS)
            .apply()
    }
}
