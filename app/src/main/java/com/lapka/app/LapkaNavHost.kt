package com.lapka.app

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.lapka.core.navigation.NavRoutes
import com.lapka.core.ui.R
import com.lapka.feature.animal.presentation.AnimalDetailScreen
import com.lapka.feature.animal.presentation.ReportAnimalScreen
import com.lapka.feature.login.presentation.OnboardingScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LapkaNavHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.startDestination
    ) {
        composable(NavRoutes.LOGIN) {
            OnboardingScreen(
                onStartHelpingClick = {
                    navController.navigate(NavRoutes.MAIN) {
                        popUpTo(NavRoutes.LOGIN) { inclusive = true }
                    }
                },
                onLoginClick = { }
            )
        }

        composable(NavRoutes.MAIN) {
            MainScreen(
                navController = navController,
                onAnimalClick = { animalId ->
                    navController.navigate(NavRoutes.animalDetail(animalId))
                }
            )
        }

        composable(NavRoutes.REPORT) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(stringResource(R.string.report_title)) },
                        navigationIcon = {
                            IconButton(onClick = { navController.popBackStack() }) {
                                Text("←")
                            }
                        }
                    )
                }
            ) { paddingValues -> Box(Modifier.padding(paddingValues)) { ReportAnimalScreen() } }
        }

        composable(NavRoutes.ANIMAL_DETAIL) {
            AnimalDetailScreen(onBackClick = { navController.popBackStack() })
        }
    }
}
