package com.coforge.task.feature.profile.ui

import androidx.lifecycle.viewModelScope
import com.coforge.task.core.common.Outcome
import com.coforge.task.core.ui.mvi.MviViewModel
import com.coforge.task.feature.customer.domain.GetCustomerUseCase
import com.coforge.task.feature.profile.domain.LogoutUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getCustomer: GetCustomerUseCase,
    private val logout: LogoutUseCase,
) : MviViewModel<ProfileState, ProfileIntent, ProfileEffect>(ProfileState()) {

    private var loadJob: Job? = null

    init {
        load()
    }

    override fun handleIntent(intent: ProfileIntent) {
        when (intent) {
            ProfileIntent.Retry -> load()
            ProfileIntent.LogoutClicked -> {
                loadJob?.cancel()
                logout()
                sendEffect(ProfileEffect.LoggedOut)
            }
        }
    }

    private fun load() {
        loadJob?.cancel()
        setState { copy(isLoading = true, error = null) }
        loadJob = viewModelScope.launch {
            when (val result = getCustomer()) {
                is Outcome.Success -> setState { copy(isLoading = false, customer = result.data) }
                is Outcome.Failure -> setState { copy(isLoading = false, error = result.error) }
            }
        }
    }
}
