package com.coforge.task.feature.home.domain

interface AccountRepository {
    suspend fun getAccounts(): List<Account>
    suspend fun getAccount(id: String): Account?
}
