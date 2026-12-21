package com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.location

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yandrii27.fuzzymacro.R
import com.yandrii27.fuzzymacro.domain.model.LocationCondition

@Composable
fun LocationConditionCard(
    selectedCondition: LocationCondition,
    onConditionSelect: (LocationCondition) -> Unit
) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stringResource(R.string.trigger_condition),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            LocationConditionOption(
                titleResId = R.string.enter_location,
                descResId = R.string.enter_location_desc,
                isSelected = selectedCondition == LocationCondition.ENTER,
                onSelect = { onConditionSelect(LocationCondition.ENTER) }
            )

            LocationConditionOption(
                titleResId = R.string.exit_location,
                descResId = R.string.exit_location_desc,
                isSelected = selectedCondition == LocationCondition.EXIT,
                onSelect = { onConditionSelect(LocationCondition.EXIT) }
            )
        }
    }
}