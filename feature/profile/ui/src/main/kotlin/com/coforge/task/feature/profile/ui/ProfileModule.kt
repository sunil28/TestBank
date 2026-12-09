package com.coforge.task.feature.profile.ui

import com.coforge.task.feature.customer.domain.CustomerRepository
import com.coforge.task.feature.login.domain.SessionManager
import com.coforge.task.feature.profile.domain.LogoutUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

// Profile has no data layer of its own, so its use case is wired here.
@Module
@InstallIn(SingletonComponent::class)
object ProfileModule {
    @Provides
    fun provideLogoutUseCase(
        sessionManager: SessionManager,
        customerRepository: CustomerRepository,
    ): LogoutUseCase = LogoutUseCase(sessionManager, customerRepository)
}
