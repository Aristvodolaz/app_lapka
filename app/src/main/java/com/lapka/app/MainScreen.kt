package com.lapka.app

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.lapka.core.navigation.NavRoutes
import com.lapka.feature.feed.presentation.screen.FeedScreen
import com.lapka.feature.feed.presentation.view.LapkaBottomNavigation

@Composable
fun MainScreen(
    navController: NavHostController,
    onAnimalClick: (String) -> Unit
) {
    var currentTab by remember { mutableStateOf(NavRoutes.TAB_FEED) }

    androidx.compose.material3.Scaffold(
        bottomBar = {
            LapkaBottomNavigation(
                currentRoute = currentTab,
                onNavigateToFeed = { currentTab = NavRoutes.TAB_FEED },
                onNavigateToMap = { currentTab = NavRoutes.TAB_MAP },
                onNavigateToReport = { navController.navigate(NavRoutes.REPORT) },
                onNavigateToFavorites = { currentTab = NavRoutes.TAB_FAVORITES },
                onNavigateToProfile = { currentTab = NavRoutes.TAB_PROFILE }
            )
        }
    ) { paddingValues ->
        when (currentTab) {
            NavRoutes.TAB_FEED -> FeedScreen(
                onAnimalClick = onAnimalClick,
                currentRoute = currentTab,
                onNavigateToFeed = {},
                onNavigateToMap = {},
                onNavigateToReport = {},
                onNavigateToFavorites = {},
                onNavigateToProfile = {},
                useScaffold = false,
                contentPadding = paddingValues
            )
            NavRoutes.TAB_MAP -> Box(Modifier.padding(paddingValues)) { MapPlaceholderScreen() }
            NavRoutes.TAB_FAVORITES -> Box(Modifier.padding(paddingValues)) { FavoritesPlaceholderScreen() }
            NavRoutes.TAB_PROFILE -> Box(Modifier.padding(paddingValues)) { ProfilePlaceholderScreen() }
            else -> FeedScreen(
                onAnimalClick = onAnimalClick,
                useScaffold = false,
                contentPadding = paddingValues
            )
        }
    }
}
