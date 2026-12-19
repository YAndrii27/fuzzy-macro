package com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.date.interval

import android.text.format.DateFormat
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.yandrii27.fuzzymacro.R
import com.yandrii27.fuzzymacro.domain.model.IntervalUnit
import com.yandrii27.fuzzymacro.ui.components.TopBarWithBackAndSaveButton
import com.yandrii27.fuzzymacro.ui.util.getDaysOfWeekInLocaleOrder
import java.time.DayOfWeek
import java.util.Locale

@Composable
fun IntervalScreen(
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit
) {
    var value by remember { mutableIntStateOf(15) }
    var selectedUnit by remember { mutableStateOf(IntervalUnit.MINUTES) }

    var enableTimeRange by remember { mutableStateOf(false) }
    var startHour by remember { mutableIntStateOf(8) }
    var startMinute by remember { mutableIntStateOf(0) }
    var endHour by remember { mutableIntStateOf(18) }
    var endMinute by remember { mutableIntStateOf(0) }

    var showStartTimePicker by remember { mutableStateOf(false) }
    var showEndTimePicker by remember { mutableStateOf(false) }

    val configuration = LocalConfiguration.current
    val locale = remember(configuration) {
        configuration.locales[0] ?: Locale.getDefault()
    }
    val daysInLocaleOrder = remember(locale) { getDaysOfWeekInLocaleOrder(locale) }

    var selectedDays by remember {
        mutableStateOf(DayOfWeek.entries.toSet())
    }

    val is24Hour = DateFormat.is24HourFormat(LocalContext.current)

    val currentConfig = remember(value, selectedUnit, enableTimeRange, startHour, startMinute, endHour, endMinute, selectedDays) {
        IntervalConfig(
            value = value,
            unit = selectedUnit,
            enableTimeRange = enableTimeRange,
            startHour = startHour,
            startMinute = startMinute,
            endHour = endHour,
            endMinute = endMinute,
            selectedDays = selectedDays
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopBarWithBackAndSaveButton(
                title = R.string.interval,
                onBackClick = onBackClick,
                onSaveClick = onSaveClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                IntervalSummaryCard(
                    config = currentConfig,
                    daysInLocaleOrder = daysInLocaleOrder,
                    is24Hour = is24Hour,
                    locale = locale
                )

                ValueDisplay(
                    value = value,
                    onValueChange = { value = it },
                    selectedUnit = selectedUnit,
                    onSelectedUnitChange = { selectedUnit = it }
                )

                ConstraintCard(
                    enableTimeRange = enableTimeRange,
                    onEnableTimeRangeChange = { enableTimeRange = it },
                    onShowStartTimePickerChange = { showStartTimePicker = it },
                    onShowEndTimePickerChange = { showEndTimePicker = it },
                    startHour = startHour,
                    startMinute = startMinute,
                    endHour = endHour,
                    endMinute = endMinute,
                    is24Hour = is24Hour,
                    locale = locale,
                    daysInLocaleOrder = daysInLocaleOrder,
                    selectedDays = selectedDays,
                    onSelectedDaysChanged = { selectedDays = it }
                )

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    if (showStartTimePicker) {
        TimeSelectionDialog(
            initialHour = startHour,
            initialMinute = startMinute,
            is24Hour = is24Hour,
            onDismiss = { showStartTimePicker = false },
            onConfirm = { h, m ->
                startHour = h
                startMinute = m
                showStartTimePicker = false
            }
        )
    }

    if (showEndTimePicker) {
        TimeSelectionDialog(
            initialHour = endHour,
            initialMinute = endMinute,
            is24Hour = is24Hour,
            onDismiss = { showEndTimePicker = false },
            onConfirm = { h, m ->
                endHour = h
                endMinute = m
                showEndTimePicker = false
            }
        )
    }
}