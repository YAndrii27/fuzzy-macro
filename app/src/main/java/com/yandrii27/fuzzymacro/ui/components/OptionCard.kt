package com.yandrii27.fuzzymacro.ui.components

import android.graphics.drawable.Drawable
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.google.accompanist.drawablepainter.rememberDrawablePainter
import com.yandrii27.fuzzymacro.R

// Option card for things like app trigger choice or file action choice
// Since I repeat myself way too much on those parts

@Composable
fun OptionCard(
    headline: String,
    leadingIcon: Painter,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconSize: Dp = 24.dp,
    tint: Color = MaterialTheme.colorScheme.primary,
) {
    ElevatedCard(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        ListItem(
            headlineContent = {
                Text(
                    headline,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            },
            leadingContent = {
                Icon(
                    painter = leadingIcon,
                    contentDescription = null,
                    modifier = Modifier.size(iconSize),
                    tint = tint
                )
            },
            trailingContent = {
                Icon(
                    painterResource(R.drawable.arrow_right_24dp),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            colors = ListItemDefaults.colors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
            )
        )
    }
}

@Composable
fun OptionCard(
    headline: String,
    @DrawableRes leadingIcon: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconSize: Dp = 24.dp,
    tint: Color = MaterialTheme.colorScheme.primary,
) {
    OptionCard(
        headline = headline,
        leadingIcon = painterResource(leadingIcon),
        onClick = onClick,
        modifier = modifier,
        iconSize = iconSize,
        tint = tint
    )
}

@Composable
fun OptionCard(
    @StringRes headline: Int,
    @DrawableRes leadingIcon: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconSize: Dp = 24.dp,
    tint: Color = MaterialTheme.colorScheme.primary,
) {
    OptionCard(
        headline = stringResource(headline),
        leadingIcon = painterResource(leadingIcon),
        onClick = onClick,
        modifier = modifier,
        iconSize = iconSize,
        tint = tint
    )
}

@Composable
fun OptionCard(
    @StringRes headline: Int,
    leadingIcon: Drawable,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconSize: Dp = 32.dp,
    tint: Color = Color.Unspecified,
) {
    OptionCard(
        headline = stringResource(headline),
        leadingIcon = rememberDrawablePainter(leadingIcon),
        onClick = onClick,
        modifier = modifier,
        iconSize = iconSize,
        tint = tint
    )
}

@Composable
fun OptionCard(
    headline: String,
    leadingIcon: Drawable,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconSize: Dp = 32.dp,
    tint: Color = Color.Unspecified,
) {
    OptionCard(
        headline = headline,
        leadingIcon = rememberDrawablePainter(leadingIcon),
        onClick = onClick,
        modifier = modifier,
        iconSize = iconSize,
        tint = tint
    )
}