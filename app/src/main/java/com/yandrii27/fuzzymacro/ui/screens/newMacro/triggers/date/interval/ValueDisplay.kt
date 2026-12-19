package com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.date.interval

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.yandrii27.fuzzymacro.R
import com.yandrii27.fuzzymacro.domain.model.IntervalUnit

@Composable
fun QuickPresets(
    value: Int,
    onValueChange: (Int) -> Unit,
    selectedUnit: IntervalUnit,
    onSelectedUnitChange: (IntervalUnit) -> Unit
) {
    Text(
        text = stringResource(R.string.presets),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )

    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        commonPresets.forEach { preset ->
            val isSelected = value == preset.value && selectedUnit == preset.unit
            FilterChip(
                selected = isSelected,
                onClick = {
                    onValueChange(preset.value)
                    onSelectedUnitChange(preset.unit)
                },
                label = {
                    Text(preset.label)
                }
            )
        }
    }
}

@Composable
fun UnitSelector(
    value: Int,
    selectedUnit: IntervalUnit,
    onSelectedUnitChange: (IntervalUnit) -> Unit
) {
    Text(
        text = stringResource(R.string.unit),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )

    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        IntervalUnit.entries.forEach { unit ->
            val isSelected = selectedUnit == unit
            FilterChip(
                selected = isSelected,
                onClick = { onSelectedUnitChange(unit) },
                label = {
                    Text(
                        text = if (value == 1) unit.singularLabel else unit.label,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                }
            )
        }
    }
}

@Composable
fun ValueDisplay(
    value: Int,
    onValueChange: (Int) -> Unit,
    selectedUnit: IntervalUnit,
    onSelectedUnitChange: (IntervalUnit) -> Unit
) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.every),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                OutlinedIconButton(
                    onClick = { if (value > 1) onValueChange(value - 1) },
                    enabled = value > 1
                ) {
                    Text("-", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.width(16.dp))

                OutlinedTextField(
                    value = value.toString(),
                    onValueChange = { newValue ->
                        val parsed = newValue.filter { it.isDigit() }.toIntOrNull()
                        if (parsed != null && parsed > 0) {
                            onValueChange(parsed)
                        } else if (newValue.isEmpty()) {
                            onValueChange(1)
                        }
                    },
                    modifier = Modifier.width(100.dp),
                    textStyle = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )

                Spacer(modifier = Modifier.width(16.dp))

                FilledIconButton(
                    onClick = { onValueChange(value + 1) }
                ) {
                    Text("+", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
            }

            UnitSelector(value, selectedUnit, onSelectedUnitChange)

            QuickPresets(value, onValueChange, selectedUnit, onSelectedUnitChange)
        }
    }
}