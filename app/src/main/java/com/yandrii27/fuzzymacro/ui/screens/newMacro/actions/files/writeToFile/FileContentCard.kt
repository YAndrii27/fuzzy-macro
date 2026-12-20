package com.yandrii27.fuzzymacro.ui.screens.newMacro.actions.files.writeToFile

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.yandrii27.fuzzymacro.R

@Composable
fun FileContentCard(
    textState: TextFieldValue,
    onTextStateChange: (TextFieldValue) -> Unit
) {
    fun insertTag(tag: String) {
        val selection = textState.selection
        val currentText = textState.text
        val newText = StringBuilder(currentText)
            .replace(selection.min, selection.max, tag)
            .toString()
        val newCursorPos = selection.min + tag.length
        onTextStateChange(TextFieldValue(
            text = newText,
            selection = TextRange(newCursorPos)
        ))
    }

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
                text = stringResource(R.string.file_content),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            OutlinedTextField(
                value = textState,
                onValueChange = { onTextStateChange(it) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                placeholder = {
                    Text(stringResource(R.string.file_content_placeholder))
                },
                shape = RoundedCornerShape(16.dp),
                trailingIcon = {
                    AnimatedVisibility(
                        visible = textState.text.isNotEmpty(),
                        enter = fadeIn(),
                        exit = fadeOut()
                    ) {
                        IconButton(
                            onClick = { onTextStateChange(TextFieldValue("")) }
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.arrow_back_24dp),
                                contentDescription = stringResource(R.string.clear_text),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Text(
                    text = stringResource(R.string.chars_count, textState.text.length),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            VariableInsertTags(insertTag = { insertTag(it) })
        }
    }
}
