package com.yandrii27.fuzzymacro.data.repository

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.app.AppItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AppSelectorRepository(
    private val context: Context
) {
    suspend fun loadApps(): List<AppItem> = withContext(Dispatchers.IO) {
        val pm = context.packageManager

        val intent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }

        pm.queryIntentActivities(intent, PackageManager.MATCH_ALL)
            .map { resolveInfo ->
                AppItem(
                    name = resolveInfo.loadLabel(pm).toString(),
                    packageName = resolveInfo.activityInfo.packageName,
                    icon = resolveInfo.loadIcon(pm)
                )
            }
            .sortedBy { it.name.lowercase() }
    }
}