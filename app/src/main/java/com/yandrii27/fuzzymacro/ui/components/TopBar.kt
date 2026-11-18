package com.yandrii27.fuzzymacro.ui.components

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yandrii27.fuzzymacro.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarWithBackButton(
    @StringRes title: Int,
    onBackClick: () -> Unit,
    actions: @Composable RowScope.() -> Unit = {},
) {
    TopAppBar(
        title = {
            Text(
                text = stringResource(title),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    painter = painterResource(R.drawable.arrow_back_24dp),
                    contentDescription = stringResource(R.string.back)
                )
            }
        },
        actions = actions
    )
}

@Composable
fun TopBarWithBackAndSaveButton(
    @StringRes title: Int,
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit
) {
    TopBarWithBackButton(
        title = title,
        onBackClick = onBackClick,
        actions = {
            Button(
                onClick = onSaveClick,
                modifier = Modifier.padding(end = 8.dp)
            ) {
                Text(stringResource(R.string.save))
            }
        }
    )
}