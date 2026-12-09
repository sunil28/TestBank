package com.coforge.task.feature.login.ui

import com.coforge.task.core.ui.mvi.UiEffect
import com.coforge.task.core.ui.mvi.UiIntent
import com.coforge.task.core.ui.mvi.UiState
import com.coforge.task.feature.login.domain.LoginFieldError

data class LoginState(
    val username: String = "",
    val password: String = "",
    val usernameError: LoginFieldError? = null,
    val passwordError: LoginFieldError? = null,
    val invalidCredentials: Boolean = false,
    val isLoading: Boolean = false,
) : UiState

sealed interface LoginIntent : UiIntent {
    data class UsernameChanged(val value: String) : LoginIntent
    data class PasswordChanged(val value: String) : LoginIntent
    data object Submit : LoginIntent
}

sealed interface LoginEffect : UiEffect {
    data object LoggedIn : LoginEffect
}
