package com.lapka.core.navigation

import kotlinx.serialization.Serializable

/**
 * Типизированные назначения навигации (для deeplinks и типажа).
 * Строковые пути — в [NavRoutes].
 */
sealed interface NavigationDestination {
    val route: String
}

@Serializable
object LoginDestination : NavigationDestination {
    override val route: String get() = NavRoutes.LOGIN
}

@Serializable
object MainDestination : NavigationDestination {
    override val route: String get() = NavRoutes.MAIN
}

@Serializable
object ReportDestination : NavigationDestination {
    override val route: String get() = NavRoutes.REPORT
}

@Serializable
data class AnimalDetailDestination(val animalId: String) : NavigationDestination {
    override val route: String get() = NavRoutes.animalDetail(animalId)
}
