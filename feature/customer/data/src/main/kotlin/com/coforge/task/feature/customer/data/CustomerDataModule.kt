package com.coforge.task.feature.customer.data

import com.coforge.task.feature.customer.domain.CustomerRepository
import com.coforge.task.feature.customer.domain.GetCustomerUseCase
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class CustomerBindingsModule {
    @Binds
    abstract fun bindCustomerRepository(impl: CustomerRepositoryImpl): CustomerRepository
}

@Module
@InstallIn(SingletonComponent::class)
object CustomerProvidesModule {
    @Provides
    @Singleton
    fun provideApi(retrofit: Retrofit): JsonPlaceholderApi = retrofit.create(JsonPlaceholderApi::class.java)

    @Provides
    fun provideGetCustomerUseCase(repository: CustomerRepository): GetCustomerUseCase =
        GetCustomerUseCase(repository)
}
