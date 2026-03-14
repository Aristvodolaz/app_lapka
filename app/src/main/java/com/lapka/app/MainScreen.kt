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
import com.lapka.feature.feed.presentation.FeedScreen
import com.lapka.feature.feed.presentation.LapkaBottomNavigation

private const val ROUTE_FEED = "feed"
private const val ROUTE_MAP = "map"
private const val ROUTE_REPORT = "report"
private const val ROUTE_FAVORITES = "favorites"
private const val ROUTE_PROFILE = "profile"

@Composable
fun MainScreen(
    navController: NavHostController,
    onAnimalClick: (String) -> Unit
) {
    var currentTab by remember { mutableStateOf(ROUTE_FEED) }

    androidx.compose.material3.Scaffold(
        bottomBar = {
            LapkaBottomNavigation(
                currentRoute = currentTab,
                onNavigateToFeed = { currentTab = ROUTE_FEED },
                onNavigateToMap = { currentTab = ROUTE_MAP },
                onNavigateToReport = { navController.navigate(ROUTE_REPORT) },
                onNavigateToFavorites = { currentTab = ROUTE_FAVORITES },
                onNavigateToProfile = { currentTab = ROUTE_PROFILE }
            )
        }
    ) { paddingValues ->
        when (currentTab) {
            ROUTE_FEED -> FeedScreen(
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
            ROUTE_MAP -> Box(Modifier.padding(paddingValues)) { MapPlaceholderScreen() }
            ROUTE_FAVORITES -> Box(Modifier.padding(paddingValues)) { FavoritesPlaceholderScreen() }
            ROUTE_PROFILE -> Box(Modifier.padding(paddingValues)) { ProfilePlaceholderScreen() }
            else -> FeedScreen(
                onAnimalClick = onAnimalClick,
                useScaffold = false,
                contentPadding = paddingValues
            )
        }
    }
}
