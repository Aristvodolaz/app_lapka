package com.lapka.core.navigation

/**
 * Единый источник путей навигации.
 * Все маршруты приложения заданы здесь.
 */
object NavRoutes {

    const val LOGIN = "login"
    const val MAIN = "main"
    const val REPORT = "report"
    const val ANIMAL_DETAIL = "animal/{animalId}"

    const val TAB_FEED = "feed"
    const val TAB_MAP = "map"
    const val TAB_FAVORITES = "favorites"
    const val TAB_PROFILE = "profile"

    fun animalDetail(animalId: String): String = "animal/$animalId"

    val startDestination: String get() = LOGIN
}
