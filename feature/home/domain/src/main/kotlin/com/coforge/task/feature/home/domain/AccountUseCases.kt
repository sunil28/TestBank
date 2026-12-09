package com.coforge.task.feature.home.domain

class GetAccountsUseCase(private val repository: AccountRepository) {
    suspend operator fun invoke(): List<Account> = repository.getAccounts()
}

class GetAccountUseCase(private val repository: AccountRepository) {
    suspend operator fun invoke(id: String): Account? = repository.getAccount(id)
}
