package com.coforge.task.feature.home.ui

import androidx.lifecycle.viewModelScope
import com.coforge.task.core.common.Outcome
import com.coforge.task.core.ui.mvi.MviViewModel
import com.coforge.task.feature.customer.domain.GetCustomerUseCase
import com.coforge.task.feature.home.domain.GetAccountsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getCustomer: GetCustomerUseCase,
    private val getAccounts: GetAccountsUseCase,
) : MviViewModel<HomeState, HomeIntent, HomeEffect>(HomeState()) {

    private var loadJob: Job? = null

    init {
        load(forceRefresh = false)
    }

    override fun handleIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.Retry -> load(forceRefresh = false)
            HomeIntent.Refresh -> load(forceRefresh = true)
            HomeIntent.RefreshErrorShown -> setState { copy(refreshError = null) }
            is HomeIntent.AccountClicked -> sendEffect(HomeEffect.OpenAccount(intent.accountId))
        }
    }

    private fun load(forceRefresh: Boolean) {
        loadJob?.cancel()
        val hasData = currentState.customer != null
        setState { copy(isLoading = !hasData, isRefreshing = hasData, error = null) }

        loadJob = viewModelScope.launch {
            val customerResult = async { getCustomer(forceRefresh) }
            val accounts = getAccounts()
            when (val result = customerResult.await()) {
                is Outcome.Success -> setState {
                    copy(
                        isLoading = false,
                        isRefreshing = false,
                        customer = result.data,
                        accounts = accounts,
                    )
                }
                is Outcome.Failure -> setState {
                    if (hasData) {
                        copy(isLoading = false, isRefreshing = false, refreshError = result.error)
                    } else {
                        copy(isLoading = false, isRefreshing = false, error = result.error)
                    }
                }
            }
        }
    }
}
