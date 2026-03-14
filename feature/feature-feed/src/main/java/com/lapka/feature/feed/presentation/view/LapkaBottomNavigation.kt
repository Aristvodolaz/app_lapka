package com.lapka.feature.feed.presentation.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lapka.core.navigation.NavRoutes
import com.lapka.core.ui.R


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
