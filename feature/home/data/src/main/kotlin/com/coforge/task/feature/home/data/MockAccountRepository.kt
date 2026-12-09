package com.coforge.task.feature.home.data

import com.coforge.task.core.common.Money
import com.coforge.task.feature.home.domain.Account
import com.coforge.task.feature.home.domain.AccountRepository
import com.coforge.task.feature.home.domain.AccountType
import kotlinx.coroutines.delay
import javax.inject.Inject

class MockAccountRepository @Inject constructor() : AccountRepository {

    private val accounts = listOf(
        Account("current-1234", AccountType.Current, "1234", Money(525_000, "GBP")),
        Account("savings-5678", AccountType.Savings, "5678", Money(1_275_000, "GBP")),
        Account("card-9012", AccountType.CreditCard, "9012", Money(120_000, "GBP")),
    )

    override suspend fun getAccounts(): List<Account> {
        delay(300)
        return accounts
    }

    override suspend fun getAccount(id: String): Account? = getAccounts().firstOrNull { it.id == id }
}
