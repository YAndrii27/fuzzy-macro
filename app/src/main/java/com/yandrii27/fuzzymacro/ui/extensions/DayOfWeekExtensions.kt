package com.yandrii27.fuzzymacro.ui.extensions

import java.time.DayOfWeek
import java.time.format.TextStyle
import java.time.temporal.WeekFields
import java.util.Locale

fun DayOfWeek.getShortName(locale: Locale = Locale.getDefault()): String {
    return getDisplayName(TextStyle.NARROW, locale)
}

fun DayOfWeek.getMediumName(locale: Locale = Locale.getDefault()): String {
    return getDisplayName(TextStyle.SHORT, locale)
}