package com.lapka.feature.login.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import com.lapka.core.ui.theme.LapkaTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lapka.core.ui.R

@Composable
fun OnboardingScreen(
    onStartHelpingClick: () -> Unit,
    onLoginClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(dimensionResource(id = R.dimen.padding_large)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.padding_huge)))
            
            // Logo
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(dimensionResource(id = R.dimen.huge_padding)) // fallback to fixed or better dimen
                        .size(40.dp)
                        .clip(RoundedCornerShape(dimensionResource(id = R.dimen.radius_medium)))
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🐾", fontSize = 20.sp)
                }
                Spacer(modifier = Modifier.width(dimensionResource(id = R.dimen.padding_medium)))
                Text(
                    text = stringResource(id = R.string.app_name),
                    style = MaterialTheme.typography.titleLarge
                )
            }

            Spacer(modifier = Modifier.weight(0.5f))

            // Central Illustration Placeholder
            Box(
                modifier = Modifier
                    .size(280.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                Text("🐾 🐾", fontSize = 60.sp)
            }

            Spacer(modifier = Modifier.weight(0.8f))

            // Text content
            Text(
                text = stringResource(id = R.string.onboarding_title),
                style = MaterialTheme.typography.displayLarge,
                textAlign = TextAlign.Center,
                color = Color(0xFF102841)
            )
            
            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.padding_medium)))
            
            Text(
                text = stringResource(id = R.string.onboarding_desc),
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = dimensionResource(id = R.dimen.padding_extra_large))
            )

            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.padding_huge)))

            // Pagination dots
            Row {
                Box(modifier = Modifier.size(24.dp, 6.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primary))
                Spacer(modifier = Modifier.width(dimensionResource(id = R.dimen.padding_small)))
                Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(Color.LightGray))
                Spacer(modifier = Modifier.width(dimensionResource(id = R.dimen.padding_small)))
                Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(Color.LightGray))
            }

            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.padding_huge)))

            // Buttons
            Button(
                onClick = onStartHelpingClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(id = R.dimen.fab_size)),
                shape = RoundedCornerShape(dimensionResource(id = R.dimen.radius_extra_large)),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text(
                    text = stringResource(id = R.string.action_start_helping),
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                )
            }

            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.padding_medium)))

            TextButton(onClick = onLoginClick) {
                Text(
                    text = stringResource(id = R.string.already_helping),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
                Text(
                    text = stringResource(id = R.string.action_login),
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
            }
            
            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.padding_extra_large)))
        }
    }
}

@Preview(name = "Onboarding", showBackground = true)
@Composable
private fun OnboardingScreenPreview() {
    LapkaTheme {
        OnboardingScreen(
            onStartHelpingClick = {},
            onLoginClick = {}
        )
    }
}
