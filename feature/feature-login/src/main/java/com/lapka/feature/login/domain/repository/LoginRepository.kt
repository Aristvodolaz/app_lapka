package com.lapka.feature.login.domain.repository

import com.lapka.base.result.DataError
import com.lapka.base.result.Result

interface LoginRepository {
    suspend fun login(email: String, pass: String): Result<Unit, DataError.Network>
}
