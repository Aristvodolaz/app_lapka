package com.lapka.core.navigation

import kotlinx.serialization.Serializable

sealed interface NavigationDestination

@Serializable
object LoginRoute : NavigationDestination

@Serializable
object FeedRoute : NavigationDestination

@Serializable
data class AnimalDetailRoute(val animalId: String) : NavigationDestination

@Serializable
object ProfileRoute : NavigationDestination
