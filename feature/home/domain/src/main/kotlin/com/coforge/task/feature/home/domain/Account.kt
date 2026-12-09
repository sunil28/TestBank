package com.coforge.task.feature.home.domain

import com.coforge.task.core.common.Money

enum class AccountType { Current, Savings, CreditCard }

data class Account(
    val id: String,
    val type: AccountType,
    val lastFour: String,
    val balance: Money,
) {
    init {
        require(lastFour.length == 4 && lastFour.all { it.isDigit() }) { "lastFour must be 4 digits" }
    }

    val maskedNumber: String get() = "**** $lastFour"
}
