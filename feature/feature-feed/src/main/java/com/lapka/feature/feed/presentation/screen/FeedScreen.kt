package com.lapka.feature.feed.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.lapka.core.navigation.NavRoutes
import com.lapka.core.ui.theme.LapkaTheme
import com.lapka.feature.feed.presentation.view.UrgentHelpSection
import com.lapka.feature.feed.presentation.view.AnimalCard
import com.lapka.feature.feed.presentation.view.CategoriesSection
import com.lapka.feature.feed.presentation.view.HeaderSection
import com.lapka.feature.feed.presentation.view.LapkaBottomNavigation
import com.lapka.feature.feed.presentation.view.SearchBar

@Composable
fun FeedScreen(
    onAnimalClick: (String) -> Unit,
    currentRoute: String = NavRoutes.TAB_FEED,
    onNavigateToFeed: () -> Unit = {},
    onNavigateToMap: () -> Unit = {},
    onNavigateToReport: () -> Unit = {},
    onNavigateToFavorites: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    useScaffold: Boolean = true,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    val feedContent: @Composable (PaddingValues) -> Unit = { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(top = 36.dp)
        ) {
            HeaderSection()
            SearchBar()
            CategoriesSection()
            UrgentHelpSection()
            LazyColumn(
                modifier = Modifier.weight(1f).padding(top = 8.dp),
                verticalArrangement = Arrangement.spacedBy(0.dp)
            ) {
                item {
                    AnimalCard(
                        name = "Дружок",
                        location = "Измайлово",
                        age = "4 года",
                        onClick = { onAnimalClick("1") },
                        isUrgent = true,
                        needHelp = true
                    )
                }
                item {
                    AnimalCard(
                        name = "Барсик",
                        location = "Сокольники",
                        age = "2 года",
                        onClick = { onAnimalClick("2") }
                    )
                }
            }
        }
    }
    if (useScaffold) {
        Scaffold(
            bottomBar = {
                LapkaBottomNavigation(
                    currentRoute = currentRoute,
                    onNavigateToFeed = onNavigateToFeed,
                    onNavigateToMap = onNavigateToMap,
                    onNavigateToReport = onNavigateToReport,
                    onNavigateToFavorites = onNavigateToFavorites,
                    onNavigateToProfile = onNavigateToProfile
                )
            }
        ) { paddingValues -> feedContent(paddingValues) }
    } else {
        feedContent(contentPadding)
    }
}

@Preview(name = "Feed", showBackground = true)
@Composable
private fun FeedScreenPreview() {
    LapkaTheme {
        FeedScreen(onAnimalClick = {})
    }
}

@Preview(name = "AnimalCard", showBackground = true)
@Composable
private fun AnimalCardPreview() {
    LapkaTheme {
        AnimalCard(
            name = "Дружок",
            location = "Измайлово",
            age = "4 года",
            onClick = {},
            isUrgent = true,
            needHelp = true
        )
    }
}

@Preview(name = "Bottom navigation", showBackground = true)
@Composable
private fun LapkaBottomNavigationPreview() {
    LapkaTheme {
        LapkaBottomNavigation(currentRoute = NavRoutes.TAB_FEED)
    }
}

