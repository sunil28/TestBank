package com.coforge.task.feature.home.ui

import com.coforge.task.core.ui.mvi.UiEffect
import com.coforge.task.core.ui.mvi.UiIntent
import com.coforge.task.core.ui.mvi.UiState
import com.coforge.task.feature.home.domain.Account

data class AccountDetailsState(
    val isLoading: Boolean = true,
    val account: Account? = null,
) : UiState

sealed interface AccountDetailsIntent : UiIntent {
    data object BackClicked : AccountDetailsIntent
}

sealed interface AccountDetailsEffect : UiEffect {
    data object NavigateBack : AccountDetailsEffect
}
