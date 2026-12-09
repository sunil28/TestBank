package com.coforge.task.feature.home.ui

import com.coforge.task.core.common.AppError
import com.coforge.task.core.ui.mvi.UiEffect
import com.coforge.task.core.ui.mvi.UiIntent
import com.coforge.task.core.ui.mvi.UiState
import com.coforge.task.feature.customer.domain.Customer
import com.coforge.task.feature.home.domain.Account

data class HomeState(
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val customer: Customer? = null,
    val accounts: List<Account> = emptyList(),
    val error: AppError? = null,
    val refreshError: AppError? = null,
) : UiState

sealed interface HomeIntent : UiIntent {
    data object Retry : HomeIntent
    data object Refresh : HomeIntent
    data object RefreshErrorShown : HomeIntent
    data class AccountClicked(val accountId: String) : HomeIntent
}

sealed interface HomeEffect : UiEffect {
    data class OpenAccount(val accountId: String) : HomeEffect
}
