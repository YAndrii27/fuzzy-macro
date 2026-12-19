package com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.date.interval

import com.yandrii27.fuzzymacro.domain.model.IntervalUnit

data class PresetInterval(
    val label: String,
    val value: Int,
    val unit: IntervalUnit
)

val commonPresets = listOf(
    PresetInterval("15m", 15, IntervalUnit.MINUTES),
    PresetInterval("30m", 30, IntervalUnit.MINUTES),
    PresetInterval("1h", 1, IntervalUnit.HOURS),
    PresetInterval("6h", 6, IntervalUnit.HOURS),
    PresetInterval("12h", 12, IntervalUnit.HOURS),
    PresetInterval("1d", 1, IntervalUnit.DAYS)
)