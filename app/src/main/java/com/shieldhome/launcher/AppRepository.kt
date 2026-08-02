package com.shieldhome.launcher

import android.content.Context
import android.content.Intent

object AppRepository {

    fun getInstalledApps(context: Context): List<AppInfo> {

        val pm = context.packageManager

        val intent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }

        return pm.queryIntentActivities(intent, 0)
            .filter { it.activityInfo.packageName != context.packageName }
            .sortedBy {
                it.loadLabel(pm).toString()
            }
            .map {
                AppInfo(
                    name = it.loadLabel(pm).toString(),
                    packageName = it.activityInfo.packageName,
                    icon = it.loadIcon(pm)
                )
            }
    }
}