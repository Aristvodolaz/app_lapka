package com.lapka.app

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.lapka.feature.feed.presentation.FeedScreen
import com.lapka.feature.login.presentation.OnboardingScreen

// String routes to avoid NullPointerException in Navigation Compose 2.8 typed routes
private const val ROUTE_LOGIN = "login"
private const val ROUTE_FEED = "feed"

@Composable
fun LapkaNavHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = ROUTE_LOGIN
    ) {
        composable(ROUTE_LOGIN) {
            OnboardingScreen(
                onStartHelpingClick = {
                    navController.navigate(ROUTE_FEED) {
                        popUpTo(ROUTE_LOGIN) { inclusive = true }
                    }
                },
                onLoginClick = {
                    // Navigate to Login/Auth if separate
                }
            )
        }

        composable(ROUTE_FEED) {
            FeedScreen(
                onAnimalClick = { animalId ->
                    // Navigate to details
                }
            )
        }
    }
}
