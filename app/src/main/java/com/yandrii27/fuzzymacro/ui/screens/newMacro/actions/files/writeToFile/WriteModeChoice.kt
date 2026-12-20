package com.yandrii27.fuzzymacro.ui.screens.newMacro.actions.files.writeToFile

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
import com.yandrii27.fuzzymacro.domain.model.WriteMode

@Composable
fun WriteModeChoice(
    writeMode: WriteMode,
    onWriteModeChange: (WriteMode) -> Unit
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
            Column {
                Text(
                    text = stringResource(R.string.write_mode),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = stringResource(R.string.write_mode_explanation),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            WriteModeOptionCard(
                titleResId = R.string.mode_overwrite,
                descResId = R.string.mode_overwrite_desc,
                isSelected = writeMode == WriteMode.OVERWRITE,
                onSelect = { onWriteModeChange(WriteMode.OVERWRITE) }
            )

            WriteModeOptionCard(
                titleResId = R.string.mode_append_new_line,
                descResId = R.string.mode_append_new_line_desc,
                isSelected = writeMode == WriteMode.APPEND_NEW_LINE,
                onSelect = { onWriteModeChange(WriteMode.APPEND_NEW_LINE) }
            )

            WriteModeOptionCard(
                titleResId = R.string.mode_append_end,
                descResId = R.string.mode_append_end_desc,
                isSelected = writeMode == WriteMode.APPEND_END,
                onSelect = { onWriteModeChange(WriteMode.APPEND_END) }
            )
        }
    }
}
