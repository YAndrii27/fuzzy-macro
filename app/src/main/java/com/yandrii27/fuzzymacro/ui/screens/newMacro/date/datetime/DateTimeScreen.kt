package com.yandrii27.fuzzymacro.ui.screens.newMacro.date.datetime

import android.text.format.DateFormat
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerSelectionMode
import androidx.compose.material3.TimePickerState
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yandrii27.fuzzymacro.R
import com.yandrii27.fuzzymacro.domain.model.DateTimeMode
import com.yandrii27.fuzzymacro.ui.components.TopBarWithBackAndSaveButton
import com.yandrii27.fuzzymacro.ui.extensions.getMediumName
import com.yandrii27.fuzzymacro.ui.extensions.getShortName
import com.yandrii27.fuzzymacro.ui.util.calculateSelectedMillis
import com.yandrii27.fuzzymacro.ui.util.getDaysOfWeekInLocaleOrder
import java.text.SimpleDateFormat
import java.time.DayOfWeek
import java.util.Calendar
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateTimeScreen(
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit,
) {
    var selectedMode by rememberSaveable { mutableStateOf(DateTimeMode.TIME_OF_DAY) }

    val configuration = LocalConfiguration.current
    val locale = remember(configuration) {
        configuration.locales[0] ?: Locale.getDefault()
    }
    val daysInLocaleOrder = remember(locale) { getDaysOfWeekInLocaleOrder(locale) }

    val calendar = remember { Calendar.getInstance() }
    val initialHour = calendar[Calendar.HOUR_OF_DAY]
    val initialMinute = calendar[Calendar.MINUTE]
    val is24Hour = DateFormat.is24HourFormat(LocalContext.current)

    val timePickerState = rememberTimePickerState(
        initialHour = initialHour,
        initialMinute = initialMinute,
        is24Hour = is24Hour
    )

    LaunchedEffect(timePickerState.hour >= 12) {
        timePickerState.selection = TimePickerSelectionMode.Hour
    }

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = System.currentTimeMillis()
    )

    var selectedDays by rememberSaveable() {
        mutableStateOf(
            setOf(
                DayOfWeek.MONDAY,
                DayOfWeek.TUESDAY,
                DayOfWeek.WEDNESDAY,
                DayOfWeek.THURSDAY,
                DayOfWeek.FRIDAY
            )
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopBarWithBackAndSaveButton(
                title = R.string.date_time,
                onBackClick = onBackClick,
                onSaveClick = onSaveClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SingleChoiceSegmentedButtonRow(
                modifier = Modifier.fillMaxWidth()
            ) {
                SegmentedButton(
                    selected = selectedMode == DateTimeMode.TIME_OF_DAY,
                    onClick = { selectedMode = DateTimeMode.TIME_OF_DAY },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
                ) {
                    Text(stringResource(R.string.time_of_day))
                }
                SegmentedButton(
                    selected = selectedMode == DateTimeMode.SPECIFIC_DATE,
                    onClick = { selectedMode = DateTimeMode.SPECIFIC_DATE },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
                ) {
                    Text(stringResource(R.string.specific_date))
                }
            }

            SummaryCard(
                mode = selectedMode,
                timePickerState = timePickerState,
                selectedDays = selectedDays,
                daysInLocaleOrder = daysInLocaleOrder,
                selectedDateMillis = datePickerState.selectedDateMillis,
                is24Hour = is24Hour,
                locale = locale
            )

            TimePickerCard(timePickerState)

            if (selectedMode == DateTimeMode.TIME_OF_DAY) {
                TimeOfDayCard(
                    daysInLocaleOrder = daysInLocaleOrder,
                    selectedDays = selectedDays,
                    onSelectedDaysChange = { selectedDays = it },
                    locale = locale
                )
            } else {
                DatePickerCard(datePickerState)
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}