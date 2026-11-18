package com.yandrii27.fuzzymacro.domain.model

enum class IntervalUnit(
    val label: String,
    val singularLabel: String,
    val secondsMultiplier: Long
) {
    SECONDS("Seconds", "Second", 1L),
    MINUTES("Minutes", "Minute", 60L),
    HOURS("Hours", "Hour", 3600L),
    DAYS("Days", "Day", 86400L),
    WEEKS("Weeks", "Week", 604800L),
    MONTHS("Months", "Month", 2592000L);
}