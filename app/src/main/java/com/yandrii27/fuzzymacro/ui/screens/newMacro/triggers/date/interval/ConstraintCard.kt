package com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.date.interval

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yandrii27.fuzzymacro.R
import com.yandrii27.fuzzymacro.ui.extensions.getShortName
import com.yandrii27.fuzzymacro.ui.util.timeFormatter
import java.time.DayOfWeek
import java.util.Locale

@Composable
fun ConstraintCard(
    enableTimeRange: Boolean,
    onEnableTimeRangeChange: (Boolean) -> Unit,
    onShowStartTimePickerChange: (Boolean) -> Unit,
    onShowEndTimePickerChange: (Boolean) -> Unit,
    startHour: Int,
    startMinute: Int,
    endHour: Int,
    endMinute: Int,
    is24Hour: Boolean,
    locale: Locale,
    daysInLocaleOrder: List<DayOfWeek>,
    selectedDays: Set<DayOfWeek>,
    onSelectedDaysChanged: (Set<DayOfWeek>) -> Unit
) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.limit_time_window),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = stringResource(R.string.limit_time_window_explanation),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = enableTimeRange,
                    onCheckedChange = { onEnableTimeRangeChange(it) }
                )
            }

            if (enableTimeRange) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    OutlinedCard(
                        onClick = { onShowStartTimePickerChange(true) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(stringResource(R.string.from), style = MaterialTheme.typography.labelMedium)
                            Text(
                                text = timeFormatter(startHour, startMinute, is24Hour, locale),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    OutlinedCard(
                        onClick = { onShowEndTimePickerChange(true) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(stringResource(R.string.to), style = MaterialTheme.typography.labelMedium)
                            Text(
                                text = timeFormatter(endHour, endMinute, is24Hour, locale),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Text(
                text = stringResource(R.string.active_days),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                daysInLocaleOrder.forEach { day ->
                    val isSelected = selectedDays.contains(day)
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            if (isSelected) {
                                if (selectedDays.size > 1) onSelectedDaysChanged(selectedDays - day)
                            } else {
                                onSelectedDaysChanged(selectedDays + day)
                            }
                        },
                        label = {
                            Text(
                                text = day.getShortName(locale),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        shape = CircleShape
                    )
                }
            }
        }
    }
}