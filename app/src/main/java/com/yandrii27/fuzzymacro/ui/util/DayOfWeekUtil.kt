package com.yandrii27.fuzzymacro.ui.util

import java.time.DayOfWeek
import java.time.temporal.WeekFields
import java.util.Locale


fun getDaysOfWeekInLocaleOrder(
    locale: Locale = Locale.getDefault()
): List<DayOfWeek> {
    val firstDay = WeekFields.of(locale).firstDayOfWeek

    return DayOfWeek.entries.sortedBy {
        (it.value - firstDay.value + 7) % 7
    }
}