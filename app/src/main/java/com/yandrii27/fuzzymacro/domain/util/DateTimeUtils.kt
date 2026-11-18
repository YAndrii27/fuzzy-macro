package com.yandrii27.fuzzymacro.domain.util

import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId

fun toEpochMillis(
    date: LocalDate,
    time: LocalTime,
    zone: ZoneId
): Long {
    return date.atTime(time)
        .atZone(zone)
        .toInstant()
        .toEpochMilli()
}