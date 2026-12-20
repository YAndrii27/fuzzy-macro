package com.yandrii27.fuzzymacro.ui.screens.newMacro.actions.files.writeToFile

import com.yandrii27.fuzzymacro.R

data class VariableTag(
    val labelResId: Int,
    val tag: String
)

val availableVariableTags = listOf(
    VariableTag(R.string.var_timestamp, "{timestamp}"),
    VariableTag(R.string.var_date, "{date}"),
    VariableTag(R.string.var_time, "{time}"),
    VariableTag(R.string.var_device_state, "{device_state}")
)
