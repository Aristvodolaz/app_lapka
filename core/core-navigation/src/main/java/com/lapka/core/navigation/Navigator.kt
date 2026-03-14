package com.lapka.core.navigation

/**
 * Контракт навигации. Реализацию предоставляет app-модуль.
 * Фичи вызывают методы интерфейса и не зависят от NavController.
 */
interface Navigator {

    fun navigateToLogin()
    fun navigateToMain()
    fun navigateToReport()
    fun navigateToAnimalDetail(animalId: String)
    fun navigateBack()
}
