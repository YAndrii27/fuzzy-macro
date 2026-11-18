package com.yandrii27.fuzzymacro.ui.util

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TimePickerState
import com.yandrii27.fuzzymacro.domain.model.DateTimeMode
import com.yandrii27.fuzzymacro.domain.util.toEpochMillis
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId


@OptIn(ExperimentalMaterial3Api::class)
fun calculateSelectedMillis(
    mode: DateTimeMode,
    timePickerState: TimePickerState,
    selectedDateMillis: Long?
): Long {
    val zone = ZoneId.systemDefault()

    val date = if (
        mode == DateTimeMode.SPECIFIC_DATE &&
        selectedDateMillis != null
    ) {
        Instant.ofEpochMilli(selectedDateMillis)
            .atZone(zone)
            .toLocalDate()
    } else {
        LocalDate.now(zone)
    }

    val time = LocalTime.of(
        timePickerState.hour,
        timePickerState.minute
    )

    return toEpochMillis(date, time, zone)
}
