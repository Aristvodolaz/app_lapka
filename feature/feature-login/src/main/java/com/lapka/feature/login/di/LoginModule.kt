package com.lapka.feature.login.di

import com.lapka.feature.login.data.DefaultLoginRepository
import com.lapka.feature.login.domain.repository.LoginRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class LoginModule {

    @Binds
    @Singleton
    abstract fun bindLoginRepository(impl: DefaultLoginRepository): LoginRepository
}
