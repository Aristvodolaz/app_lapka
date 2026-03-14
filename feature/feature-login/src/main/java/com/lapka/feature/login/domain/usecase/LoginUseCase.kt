package com.lapka.feature.login.domain.usecase

import com.lapka.base.dispatchers.DispatcherProvider
import com.lapka.base.result.DataError
import com.lapka.base.result.Result
import com.lapka.base.usecase.BaseUseCase
import com.lapka.feature.login.domain.repository.LoginRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: LoginRepository,
    dispatchers: DispatcherProvider
) : BaseUseCase<LoginUseCase.Params, Result<Unit, DataError.Network>>(dispatchers) {

    data class Params(val email: String, val pass: String)

    override suspend fun execute(parameters: Params): Result<Unit, DataError.Network> {
        return repository.login(parameters.email, parameters.pass)
    }
}
