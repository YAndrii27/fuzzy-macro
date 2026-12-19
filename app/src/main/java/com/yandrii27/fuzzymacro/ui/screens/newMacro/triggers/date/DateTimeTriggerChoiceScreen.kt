package com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.date

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yandrii27.fuzzymacro.R
import com.yandrii27.fuzzymacro.ui.components.TopBarWithBackButton

@Composable
fun TriggerCard(
    @StringRes headline: Int,
    @StringRes explanation: Int,
    @DrawableRes leadingIcon: Int,
    @DrawableRes trailingIcon: Int,
    onClick: () -> Unit
) {
    ElevatedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        ListItem(
            headlineContent = {
                Text(
                    stringResource(headline),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            },
            supportingContent = {
                Text(
                    stringResource(explanation),
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            leadingContent = {
                Icon(
                    painterResource(leadingIcon),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            trailingContent = {
                Icon(
                    painterResource(trailingIcon),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            colors = ListItemDefaults.colors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
            )
        )
    }
}

@Composable
fun DateTimeTriggerChoiceScreen(
    onBackClick: () -> Unit,
    onDateTimeChoiceClick: () -> Unit = {},
    onIntervalChoiceClick: () -> Unit = {}
) {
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
            TriggerCard(
                headline = R.string.date_time,
                explanation = R.string.date_time_explanation,
                leadingIcon = R.drawable.schedule_24dp,
                trailingIcon = R.drawable.arrow_right_24dp,
                onClick = onDateTimeChoiceClick
            )

            TriggerCard(
                headline = R.string.interval,
                explanation = R.string.interval_explanation,
                leadingIcon = R.drawable.laps_24dp,
                trailingIcon = R.drawable.arrow_right_24dp,
                onClick = onIntervalChoiceClick
            )
        }
    }
}
