package com.yandrii27.fuzzymacro.ui.screens.newMacro.actions.files

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.unit.dp
import com.yandrii27.fuzzymacro.R
import com.yandrii27.fuzzymacro.domain.model.FileOperation
import com.yandrii27.fuzzymacro.ui.components.OptionCard
import com.yandrii27.fuzzymacro.ui.components.TopBarWithBackButton

@Composable
fun FilesScreen(
    onBackClick: () -> Unit,
    onReadFromFileClick: () -> Unit,
    onWriteToFileClick: () -> Unit
) {
    var pendingOperation by remember{
        mutableStateOf<FileOperation?>(null)
    }

    val filePickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            when (pendingOperation) {
                FileOperation.READ -> { onReadFromFileClick() }
                FileOperation.WRITE -> { onWriteToFileClick() }
                null -> { /* TODO: add some error message? */ }
            }
        }
    }

    Scaffold(
        topBar = {
            TopBarWithBackButton(
                title = R.string.choose_action,
                onBackClick = { onBackClick() },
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
            OptionCard(
                headline = R.string.read_from_file,
                leadingIcon = R.drawable.read_file_24dp,
                onClick = {
                    pendingOperation = FileOperation.READ
                    filePickerLauncher.launch(arrayOf("*/*"))
                }
            )

            OptionCard(
                headline = R.string.write_to_file,
                leadingIcon = R.drawable.write_file_24dp,
                onClick = {
                    pendingOperation = FileOperation.WRITE
                    filePickerLauncher.launch(arrayOf("*/*"))
                }
            )
        }
    }
}