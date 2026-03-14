package com.lapka.feature.feed.presentation.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.lapka.core.ui.R


@Composable
fun UrgentHelpSection() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = dimensionResource(id = R.dimen.padding_large))
            .clickable { },
        shape = RoundedCornerShape(dimensionResource(id = R.dimen.radius_card)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFDE9E4))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(id = R.dimen.padding_medium)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(dimensionResource(id = R.dimen.icon_size_large))
                    .clip(RoundedCornerShape(dimensionResource(id = R.dimen.radius_large)))
                    .background(Color(0xFFFF5252)),
                contentAlignment = Alignment.Center
            ) {
                Text("🚨", fontSize = 24.sp)
            }
            Spacer(modifier = Modifier.width(dimensionResource(id = R.dimen.padding_medium)))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(id = R.string.urgent_help_title),
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFFFF5252)
                )
                Text(
                    text = stringResource(id = R.string.urgent_help_desc),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
            Text("›", fontSize = 24.sp, color = Color.Gray)
        }
    }
}