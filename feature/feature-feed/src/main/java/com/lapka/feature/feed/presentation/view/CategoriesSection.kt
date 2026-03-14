package com.lapka.feature.feed.presentation.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.lapka.core.ui.R


@Composable
fun CategoriesSection() {
    val categories = listOf(
        stringResource(id = R.string.category_all),
        stringResource(id = R.string.category_cats),
        stringResource(id = R.string.category_dogs),
        stringResource(id = R.string.category_urgent)
    )
    LazyRow(
        contentPadding = PaddingValues(
            horizontal = dimensionResource(id = R.dimen.padding_large),
            vertical = dimensionResource(id = R.dimen.padding_medium)
        ),
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.radius_medium))
    ) {
        items(categories) { category ->
            val isSelected = category == stringResource(id = R.string.category_all)
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(dimensionResource(id = R.dimen.radius_large)))
                    .background(if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface)
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Text(
                    text = category,
                    color = if (isSelected) Color.White else Color.Black,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}