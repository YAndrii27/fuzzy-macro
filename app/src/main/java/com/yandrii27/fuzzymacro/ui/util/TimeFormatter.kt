package com.yandrii27.fuzzymacro.ui.util

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

fun timeFormatter(hour: Int, minute: Int, is24Hour: Boolean, locale: Locale): String {
    val cal = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, hour)
        set(Calendar.MINUTE, minute)
    }
    val pattern = if (is24Hour) "HH:mm" else "hh:mm a"
    return SimpleDateFormat(pattern, locale).format(cal.time)
}