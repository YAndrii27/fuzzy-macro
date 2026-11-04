package com.yandrii27.fuzzymacro.ui.screens.newMacro

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yandrii27.fuzzymacro.R

enum class OptionSection {
    TRIGGER,
    ACTION,
    LIMITATION
}

enum class OptionType {
    APP,
    DEVICE_STATE,
    DATE_OR_TIME,
    LOCATION,
    SETTINGS,
    FILES,
    NOTIFICATIONS
}

data class OptionItem(
    val section: OptionSection,
    val type: OptionType,
    val labelResourceID: Int,
    val subLabelResourceID: Int,
    val leadingIconResourceID: Int
)

val triggerOptions = listOf(
    OptionItem(
        OptionSection.TRIGGER,
        OptionType.APP,
        R.string.app,
        R.string.app_sublabel,
        R.drawable.window_24dp
    ),
    OptionItem(
        OptionSection.TRIGGER,
        OptionType.DEVICE_STATE,
        R.string.device_state,
        R.string.device_state_sublabel,
        R.drawable.battery_charging_24dp
    ),
    OptionItem(
        OptionSection.TRIGGER,
        OptionType.DATE_OR_TIME,
        R.string.date_or_time,
        R.string.date_or_time_sublabel,
        R.drawable.alarm_24dp
    ),
    OptionItem(
        OptionSection.TRIGGER,
        OptionType.LOCATION,
        R.string.location,
        R.string.location_sublabel,
        R.drawable.location_24dp
    )
)

val actionOptions = listOf(
    OptionItem(
        OptionSection.ACTION,
        OptionType.APP,
        R.string.app,
        R.string.app_sublabel,
        R.drawable.window_24dp
    ),
    OptionItem(
        OptionSection.ACTION,
        OptionType.DEVICE_STATE,
        R.string.device_state,
        R.string.device_state_sublabel,
        R.drawable.battery_charging_24dp
    ),
    OptionItem(
        OptionSection.ACTION,
        OptionType.SETTINGS,
        R.string.settings,
        R.string.settings_sublabel,
        R.drawable.settings_24dp
    ),
    OptionItem(
        OptionSection.ACTION,
        OptionType.FILES,
        R.string.files,
        R.string.files_sublabel,
        R.drawable.files_24dp
    ),
    OptionItem(
        OptionSection.ACTION,
        OptionType.NOTIFICATIONS,
        R.string.notifications,
        R.string.notifications_sublabel,
        R.drawable.notifications_24dp
    )
)

val limitationOptions = listOf(
    OptionItem(
        OptionSection.LIMITATION,
        OptionType.APP,
        R.string.app,
        R.string.app_sublabel,
        R.drawable.window_24dp
    ),
    OptionItem(
        OptionSection.LIMITATION,
        OptionType.DEVICE_STATE,
        R.string.device_state,
        R.string.device_state_sublabel,
        R.drawable.battery_charging_24dp
    ),
    OptionItem(
        OptionSection.LIMITATION,
        OptionType.DATE_OR_TIME,
        R.string.date_or_time,
        R.string.date_or_time_sublabel,
        R.drawable.alarm_24dp
    ),
    OptionItem(
        OptionSection.LIMITATION,
        OptionType.LOCATION,
        R.string.location,
        R.string.location_sublabel,
        R.drawable.location_24dp
    )
)

@Composable
fun Chips(
    options: List<OptionItem>,
    onOptionClick: (OptionSection, OptionType) -> Unit
) {
    options.forEach { option ->
        AssistChip(
            colors = AssistChipDefaults.assistChipColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                labelColor = MaterialTheme.colorScheme.onSurface
            ),
            onClick = { onOptionClick(option.section, option.type) },
            label = {
                Text(
                    stringResource(option.labelResourceID),
                    fontWeight = FontWeight.Bold
                )
            },
            leadingIcon = {
                Icon(
                    painterResource(option.leadingIconResourceID),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            shape = RoundedCornerShape(12.dp)
        )
    }
}

@Composable
fun ListSurface(
    options: List<OptionItem>,
    onOptionClick: (OptionSection, OptionType) -> Unit
) {
    options.forEach { option ->
        OutlinedCard(
            onClick = { onOptionClick(option.section, option.type) },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.outlinedCardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
            )
        ) {
            ListItem(
                headlineContent = {
                    Text(
                        stringResource(option.labelResourceID),
                        fontWeight = FontWeight.Bold
                    )
                },
                supportingContent = {
                    Text(
                        stringResource(option.subLabelResourceID)
                    )
                },
                leadingContent = {
                    Box(
                        modifier = Modifier.background(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(12.dp)
                        )
                    ) {
                        Icon(
                            painterResource(option.leadingIconResourceID),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                },
                trailingContent = {
                    Icon(
                        painterResource(R.drawable.arrow_right_24dp),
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
}