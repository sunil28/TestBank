package com.coforge.task.feature.login.data

import com.coforge.task.feature.login.domain.AuthRepository
import com.coforge.task.feature.login.domain.LoginUseCase
import com.coforge.task.feature.login.domain.SessionManager
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class LoginBindingsModule {
    @Binds
    abstract fun bindAuthRepository(impl: MockAuthRepository): AuthRepository

    @Binds
    abstract fun bindSessionManager(impl: InMemorySessionManager): SessionManager
}

@Module
@InstallIn(SingletonComponent::class)
object LoginUseCaseModule {
    @Provides
    fun provideLoginUseCase(
        authRepository: AuthRepository,
        sessionManager: SessionManager,
    ): LoginUseCase = LoginUseCase(authRepository, sessionManager)
}
