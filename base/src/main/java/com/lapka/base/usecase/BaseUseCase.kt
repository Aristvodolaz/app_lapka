package com.lapka.base.usecase

import com.lapka.base.dispatchers.DispatcherProvider
import kotlinx.coroutines.withContext

abstract class BaseUseCase<in P, out R>(private val dispatcherProvider: DispatcherProvider) {
    
    suspend operator fun invoke(params: P): R {
        return withContext(dispatcherProvider.io) {
            execute(params)
        }
    }

    protected abstract suspend fun execute(params: P): R
}
