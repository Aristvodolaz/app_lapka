package com.lapka.feature.login.data

import com.lapka.base.result.DataError
import com.lapka.base.result.Result
import com.lapka.feature.login.domain.repository.LoginRepository
import javax.inject.Inject

/**
 * Stub implementation of LoginRepository so Hilt can provide it.
 * Replace with real API call when backend is ready.
 */
class DefaultLoginRepository @Inject constructor() : LoginRepository {
    override suspend fun login(email: String, pass: String): Result<Unit, DataError.Network> {
        return Result.Success(Unit)
    }
}
