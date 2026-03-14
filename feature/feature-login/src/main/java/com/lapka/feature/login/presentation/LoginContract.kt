package com.lapka.feature.login.presentation

import com.lapka.base.mvi.UiEffect
import com.lapka.base.mvi.UiIntent
import com.lapka.base.mvi.UiState

data class LoginState(
    val email: String = "",
    val pass: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
) : UiState

sealed interface LoginIntent : UiIntent {
    data class OnEmailChanged(val email: String) : LoginIntent
    data class OnPassChanged(val pass: String) : LoginIntent
    object OnLoginClicked : LoginIntent
}

sealed interface LoginEffect : UiEffect {
    object NavigateToFeed : LoginEffect
    data class ShowError(val message: String) : LoginEffect
}
