package com.lapka.feature.feed.presentation.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lapka.core.navigation.NavRoutes
import com.lapka.core.ui.R
import com.lapka.core.ui.theme.LapkaTheme
import com.lapka.feature.feed.presentation.UrgentHelpSection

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
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(paddingValues)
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


@Composable
fun LapkaBottomNavigation(
    currentRoute: String = NavRoutes.TAB_FEED,
    onNavigateToFeed: () -> Unit = {},
    onNavigateToMap: () -> Unit = {},
    onNavigateToReport: () -> Unit = {},
    onNavigateToFavorites: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {}
) {
    Surface(
        shadowElevation = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(contentAlignment = Alignment.BottomCenter) {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 0.dp
            ) {
                NavigationBarItem(
                    selected = currentRoute == NavRoutes.TAB_FEED,
                    onClick = onNavigateToFeed,
                    icon = { Text("🏠", fontSize = 24.sp) },
                    label = {
                        Text(
                            stringResource(id = R.string.nav_main),
                            color = if (currentRoute == NavRoutes.TAB_FEED) MaterialTheme.colorScheme.primary else Color.Gray
                        )
                    }
                )
                NavigationBarItem(
                    selected = currentRoute == NavRoutes.TAB_MAP,
                    onClick = onNavigateToMap,
                    icon = { Text("🌍", fontSize = 24.sp) },
                    label = {
                        Text(
                            stringResource(id = R.string.nav_map),
                            color = if (currentRoute == NavRoutes.TAB_MAP) MaterialTheme.colorScheme.primary else Color.Gray
                        )
                    }
                )
                Spacer(modifier = Modifier.width(72.dp))
                NavigationBarItem(
                    selected = currentRoute == NavRoutes.TAB_FAVORITES,
                    onClick = onNavigateToFavorites,
                    icon = { Text("❤️", fontSize = 24.sp) },
                    label = {
                        Text(
                            stringResource(id = R.string.nav_favorites),
                            color = if (currentRoute == NavRoutes.TAB_FAVORITES) MaterialTheme.colorScheme.primary else Color.Gray
                        )
                    }
                )
                NavigationBarItem(
                    selected = currentRoute == NavRoutes.TAB_PROFILE,
                    onClick = onNavigateToProfile,
                    icon = { Text("👤", fontSize = 24.sp) },
                    label = {
                        Text(
                            stringResource(id = R.string.nav_profile),
                            color = if (currentRoute == NavRoutes.TAB_PROFILE) MaterialTheme.colorScheme.primary else Color.Gray
                        )
                    }
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.offset(y = (-20).dp)
            ) {
                FloatingActionButton(
                    onClick = onNavigateToReport,
                    modifier = Modifier.size(dimensionResource(id = R.dimen.fab_size)),
                    shape = CircleShape,
                    containerColor = MaterialTheme.colorScheme.primary,
                    elevation = FloatingActionButtonDefaults.elevation(
                        defaultElevation = 4.dp,
                        pressedElevation = 8.dp
                    )
                ) {
                    Text("+", fontSize = 32.sp, color = Color.White)
                }
                Text(stringResource(id = R.string.nav_report), fontSize = 10.sp, color = Color.Gray)
            }
        }
    }
}
