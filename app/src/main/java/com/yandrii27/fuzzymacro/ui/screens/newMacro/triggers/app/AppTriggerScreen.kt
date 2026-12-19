package com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.app

import android.content.pm.PackageManager
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.google.accompanist.drawablepainter.rememberDrawablePainter
import com.yandrii27.fuzzymacro.R
import com.yandrii27.fuzzymacro.ui.components.OptionCard
import com.yandrii27.fuzzymacro.ui.components.TopBarWithBackButton

enum class AppTrigger {
    OPENED,
    CLOSED
}

@Composable
fun AppTriggerScreen(
    packageName: String,
    onBackClick: () -> Unit,
    onSelect: (AppTrigger) -> Unit
) {
    val context = LocalContext.current
    val pm = context.packageManager

    val appInfo = try {
        pm.getApplicationInfo(packageName, 0)
    } catch (_: PackageManager.NameNotFoundException) {
        null
    }

    val appName = appInfo?.let { pm.getApplicationLabel(it).toString() } ?: packageName
    val appIcon = appInfo?.let { pm.getApplicationIcon(it) }

    Scaffold(
        topBar = {
            TopBarWithBackButton(
                title = R.string.choose_trigger,
                onBackClick = onBackClick
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.outlinedCardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (appIcon != null) {
                        Image(
                            painter = rememberDrawablePainter(appIcon),
                            contentDescription = appName,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Fit
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                    }
                    Column {
                        Text(
                            text = stringResource(R.string.target_app),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                        )
                        Text(
                            text = appName,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            OptionCard(
                headline = stringResource(R.string.app_opens, appName),
                leadingIcon = R.drawable.window_24dp,
                onClick = { onSelect(AppTrigger.OPENED) }
            )

            OptionCard(
                headline = stringResource(R.string.app_closes, appName),
                leadingIcon = R.drawable.window_24dp,
                onClick = { onSelect(AppTrigger.CLOSED) }
            )
        }
    }
}
