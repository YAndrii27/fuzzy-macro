package com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.date.interval

import com.yandrii27.fuzzymacro.domain.model.IntervalUnit
import java.time.DayOfWeek

data class IntervalConfig(
    val value: Int = 15,
    val unit: IntervalUnit = IntervalUnit.MINUTES,
    val enableTimeRange: Boolean = false,
    val startHour: Int = 8,
    val startMinute: Int = 0,
    val endHour: Int = 18,
    val endMinute: Int = 0,
    val selectedDays: Set<DayOfWeek> = DayOfWeek.entries.toSet()
) {
    fun toTotalSeconds(): Long = value * unit.secondsMultiplier
}