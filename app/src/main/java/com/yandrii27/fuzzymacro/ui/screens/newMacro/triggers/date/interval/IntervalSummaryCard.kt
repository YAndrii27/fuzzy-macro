package com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.date.interval

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yandrii27.fuzzymacro.R
import com.yandrii27.fuzzymacro.ui.extensions.getMediumName
import com.yandrii27.fuzzymacro.ui.util.timeFormatter
import java.time.DayOfWeek
import java.util.Locale

@Composable
fun IntervalSummaryCard(
    config: IntervalConfig,
    daysInLocaleOrder: List<DayOfWeek>,
    is24Hour: Boolean,
    locale: Locale
) {
    val unitText = if (config.value == 1) config.unit.singularLabel.lowercase(locale) else config.unit.label.lowercase(locale)
    val baseSummary = "Triggers every ${config.value} $unitText"

    val constraintSummary = buildString {
        if (config.enableTimeRange) {
            val fromText = timeFormatter(config.startHour, config.startMinute, is24Hour, locale)
            val toText = timeFormatter(config.endHour, config.endMinute, is24Hour, locale)
            append("Between $fromText and $toText")
        }

        if (config.selectedDays.size < 7) {
            val daysText = when {
                config.selectedDays.isEmpty() -> "No active days"
                config.selectedDays == setOf(
                    DayOfWeek.MONDAY,
                    DayOfWeek.TUESDAY,
                    DayOfWeek.WEDNESDAY,
                    DayOfWeek.THURSDAY,
                    DayOfWeek.FRIDAY
                ) -> "Weekdays"
                config.selectedDays == setOf(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY) -> "Weekends"
                else -> daysInLocaleOrder.filter { it in config.selectedDays }.joinToString(", ") { it.getMediumName(locale) }
            }
            if (isNotEmpty()) append(" on ")
            append("($daysText)")
        }
    }

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.laps_24dp),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.padding(end = 12.dp)
            )
            Column {
                Text(
                    text = "Interval Trigger",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                )
                Text(
                    text = baseSummary,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                if (constraintSummary.isNotEmpty()) {
                    Text(
                        text = constraintSummary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                    )
                }
            }
        }
    }
}