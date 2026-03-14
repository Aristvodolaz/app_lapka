package com.lapka.feature.login.presentation

import androidx.lifecycle.viewModelScope
import com.lapka.base.mvi.BaseViewModel
import com.lapka.base.result.DataError
import com.lapka.base.result.Result
import com.lapka.feature.login.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : BaseViewModel<LoginState, LoginIntent, LoginEffect>(LoginState()) {

    override fun onIntent(intent: LoginIntent) {
        when (intent) {
            is LoginIntent.OnEmailChanged -> updateState { copy(email = intent.email) }
            is LoginIntent.OnPassChanged -> updateState { copy(pass = intent.pass) }
            is LoginIntent.OnLoginClicked -> performLogin()
        }
    }

    private fun performLogin() {
        val state = uiState.value
        updateState { copy(isLoading = true) }
        
        viewModelScope.launch {
            val result = loginUseCase(LoginUseCase.Params(state.email, state.pass))
            updateState { copy(isLoading = false) }
            
            when (result) {
                is Result.Success<Unit, DataError.Network> -> sendEffect(LoginEffect.NavigateToFeed)
                is Result.Error<Unit, DataError.Network> -> sendEffect(LoginEffect.ShowError("Login failed"))
            }
        }
    }
}
