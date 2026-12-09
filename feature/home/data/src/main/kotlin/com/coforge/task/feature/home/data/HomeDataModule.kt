package com.coforge.task.feature.home.data

import com.coforge.task.feature.home.domain.AccountRepository
import com.coforge.task.feature.home.domain.GetAccountUseCase
import com.coforge.task.feature.home.domain.GetAccountsUseCase
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HomeBindingsModule {
    @Binds
    abstract fun bindAccountRepository(impl: MockAccountRepository): AccountRepository
}

@Module
@InstallIn(SingletonComponent::class)
object HomeUseCaseModule {
    @Provides
    fun provideGetAccountsUseCase(repository: AccountRepository) = GetAccountsUseCase(repository)

    @Provides
    fun provideGetAccountUseCase(repository: AccountRepository) = GetAccountUseCase(repository)
}
