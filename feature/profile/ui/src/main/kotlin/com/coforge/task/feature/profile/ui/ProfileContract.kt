package com.coforge.task.feature.profile.ui

import com.coforge.task.core.common.AppError
import com.coforge.task.core.ui.mvi.UiEffect
import com.coforge.task.core.ui.mvi.UiIntent
import com.coforge.task.core.ui.mvi.UiState
import com.coforge.task.feature.customer.domain.Customer

data class ProfileState(
    val isLoading: Boolean = true,
    val customer: Customer? = null,
    val error: AppError? = null,
) : UiState

sealed interface ProfileIntent : UiIntent {
    data object Retry : ProfileIntent
    data object LogoutClicked : ProfileIntent
}

sealed interface ProfileEffect : UiEffect {
    data object LoggedOut : ProfileEffect
}
