package com.coforge.task.feature.home.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.coforge.task.core.ui.mvi.MviViewModel
import com.coforge.task.feature.home.domain.GetAccountUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getAccount: GetAccountUseCase,
) : MviViewModel<AccountDetailsState, AccountDetailsIntent, AccountDetailsEffect>(AccountDetailsState()) {

    private val accountId = savedStateHandle.toRoute<AccountDetailsDestination>().accountId

    init {
        viewModelScope.launch {
            val account = getAccount(accountId)
            setState { copy(isLoading = false, account = account) }
        }
    }

    override fun handleIntent(intent: AccountDetailsIntent) {
        when (intent) {
            AccountDetailsIntent.BackClicked -> sendEffect(AccountDetailsEffect.NavigateBack)
        }
    }
}
