package com.yandrii27.fuzzymacro.ui.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.yandrii27.fuzzymacro.R
import com.yandrii27.fuzzymacro.domain.model.DateTimeMode
import com.yandrii27.fuzzymacro.ui.extensions.getMediumName
import java.text.SimpleDateFormat
import java.time.DayOfWeek
import java.util.Date
import java.util.Locale

@Composable
fun daysChoiceSummary(
    selectedDays: Set<DayOfWeek>,
    daysInLocaleOrder: List<DayOfWeek>,
    selectedDateMillis: Long?,
    locale: Locale,
    timeFormatted: String,
    mode: DateTimeMode
): String {
    when (mode) {
        DateTimeMode.TIME_OF_DAY -> {
            val daysText = when {
                selectedDays.size == 7 -> stringResource(R.string.every_day)
                selectedDays.isEmpty() -> stringResource(R.string.no_days_selected)
                selectedDays == setOf(
                    DayOfWeek.MONDAY,
                    DayOfWeek.TUESDAY,
                    DayOfWeek.WEDNESDAY,
                    DayOfWeek.THURSDAY,
                    DayOfWeek.FRIDAY
                ) -> stringResource(R.string.weekdays)
                selectedDays == setOf(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY) -> stringResource(R.string.weekends)
                else -> daysInLocaleOrder.filter { it in selectedDays }.joinToString(", ") { it.getMediumName(locale) }
            }
            return "At $timeFormatted ($daysText)"
        }
        DateTimeMode.SPECIFIC_DATE -> {
            val dateText = selectedDateMillis?.let {
                SimpleDateFormat("EEE, MMM d, yyyy", locale).format(Date(it))
            } ?: stringResource(R.string.no_date_selected)
            return "On $dateText at $timeFormatted"
        }
    }
}