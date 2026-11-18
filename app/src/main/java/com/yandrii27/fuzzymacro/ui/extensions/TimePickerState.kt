package com.yandrii27.fuzzymacro.ui.extensions

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TimePickerState
import com.yandrii27.fuzzymacro.ui.util.timeFormatter
import java.util.Locale


@OptIn(ExperimentalMaterial3Api::class)
fun TimePickerState.format(
    is24Hour: Boolean,
    locale: Locale
): String {
    return timeFormatter(hour, minute, is24Hour, locale)
}