package com.yandrii27.fuzzymacro.ui.screens.newMacro.actions.files.writeToFile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.yandrii27.fuzzymacro.R
import com.yandrii27.fuzzymacro.domain.model.WriteMode
import com.yandrii27.fuzzymacro.ui.components.TopBarWithBackAndSaveButton

@Composable
fun WriteToFileScreen(
    onBackClick: () -> Unit,
    onSaveClick: (content: String, writeMode: WriteMode) -> Unit = { _, _ -> }
) {
    val initialText = "{timestamp}: Macro Executed"
    var textState by remember {
        mutableStateOf(
            TextFieldValue(
                text = initialText,
                selection = TextRange(initialText.length)
            )
        )
    }
    var selectedWriteMode by remember { mutableStateOf(WriteMode.OVERWRITE) }

    Scaffold(
        topBar = {
            TopBarWithBackAndSaveButton(
                title = R.string.write_to_file,
                onBackClick = onBackClick,
                onSaveClick = {
                    onSaveClick(textState.text, selectedWriteMode)
                }
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            WriteToFileSummaryCard(
                text = textState.text,
                writeMode = selectedWriteMode
            )

            FileContentCard(
                textState = textState,
                onTextStateChange = { textState = it }
            )

            WriteModeChoice(
                writeMode = selectedWriteMode,
                onWriteModeChange = { selectedWriteMode = it }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
