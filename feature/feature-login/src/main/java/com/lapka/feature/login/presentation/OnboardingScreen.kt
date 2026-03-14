package com.lapka.feature.login.presentation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.floor
import com.lapka.core.ui.R
import com.lapka.core.ui.theme.LapkaTheme
import com.lapka.feature.login.presentation.view.OnboardingStepContent

@Composable
fun OnboardingScreen(
    onStartHelpingClick: () -> Unit,
    onLoginClick: () -> Unit
) {
    var currentStep by remember { mutableIntStateOf(0) }
    val totalSteps = 3

    val backgroundColor by animateColorAsState(
        targetValue = when (currentStep) {
            0 -> Color(0xFFFFF7F5)
            1 -> Color(0xFFE8F5E9)
            else -> Color(0xFFE3F2FD)
        },
        label = "bg"
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        backgroundColor,
                        Color.White
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(dimensionResource(id = R.dimen.padding_large)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.padding_huge)))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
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
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFF1A1C1E)
                )
            }

            Spacer(modifier = Modifier.weight(0.4f))

            AnimatedContent(
                targetState = currentStep,
                transitionSpec = {
                    val direction = if (targetState > initialState) 1 else -1
                    (slideInHorizontally(animationSpec = tween(300)) { fullWidth -> direction * fullWidth } + fadeIn(
                        animationSpec = tween(300)
                    ))
                        .togetherWith(
                            slideOutHorizontally(animationSpec = tween(300)) { fullWidth -> -direction * fullWidth } + fadeOut(
                                animationSpec = tween(300)
                            )
                        )
                },
                label = "onboarding_step"
            ) { step ->
                when (step) {
                    0 -> OnboardingStepContent(
                        emoji = "🐾 🐾",
                        emojiSize = 72.sp,
                        circleColor = Color(0xFFFDE9E4),
                        titleRes = R.string.onboarding_1_title,
                        descRes = R.string.onboarding_1_desc
                    )

                    1 -> OnboardingStepContent(
                        emoji = "🏠",
                        emojiSize = 80.sp,
                        circleColor = Color(0xFFE8F5E9),
                        titleRes = R.string.onboarding_2_title,
                        descRes = R.string.onboarding_2_desc
                    )

                    else -> OnboardingStepContent(
                        emoji = "💙",
                        emojiSize = 80.sp,
                        circleColor = Color.White,
                        titleRes = R.string.onboarding_3_title,
                        descRes = R.string.onboarding_3_desc
                    )
                }
            }

            Spacer(modifier = Modifier.weight(0.5f))

            val dotSize = 6.dp
            val dotSlotWidth = 14.dp
            val gap = 8.dp
            val pillWidthBase = 24.dp
            val stepSpan = dotSlotWidth + gap
            val animatedStep by animateFloatAsState(
                targetValue = currentStep.toFloat(),
                animationSpec = tween(durationMillis = 400),
                label = "step"
            )
            val progress = animatedStep - floor(animatedStep).toFloat()
            val stretchFactor = 4f * progress * (1f - progress)
            val pillWidth = pillWidthBase + (stepSpan.value * stretchFactor).dp
            val pillOffsetX = (-5f + stepSpan.value * animatedStep).dp

            Box(
                modifier = Modifier
                    .height(6.dp)
                    .widthIn(min = 70.dp)
                    .padding(horizontal = 5.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(gap),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(totalSteps) {
                        Box(
                            modifier = Modifier
                                .size(dotSlotWidth, dotSize)
                                .clip(CircleShape)
                                .background(Color.LightGray.copy(alpha = 0.4f))
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .offset(x = pillOffsetX)
                        .size(pillWidth, dotSize)
                        .clip(RoundedCornerShape(3.dp))
                        .background(MaterialTheme.colorScheme.primary)
                )
            }

            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.padding_huge)))

            Button(
                onClick = {
                    if (currentStep < totalSteps - 1) {
                        currentStep++
                    } else {
                        onStartHelpingClick()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(dimensionResource(id = R.dimen.radius_extra_large)),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 2.dp,
                    pressedElevation = 4.dp
                )
            ) {
                Text(
                    text = if (currentStep < totalSteps - 1) {
                        stringResource(id = R.string.action_continue)
                    } else {
                        stringResource(id = R.string.action_start_helping) + " 🐾"
                    },
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.padding_medium)))

            TextButton(onClick = onLoginClick) {
                Text(
                    text = stringResource(id = R.string.action_login_account),
                    style = MaterialTheme.typography.bodyMedium,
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
