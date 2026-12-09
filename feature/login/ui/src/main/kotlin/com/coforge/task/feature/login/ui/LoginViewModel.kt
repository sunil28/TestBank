package com.coforge.task.feature.login.ui

import androidx.lifecycle.viewModelScope
import com.coforge.task.core.ui.mvi.MviViewModel
import com.coforge.task.feature.login.domain.LoginResult
import com.coforge.task.feature.login.domain.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val login: LoginUseCase,
) : MviViewModel<LoginState, LoginIntent, LoginEffect>(LoginState()) {

    override fun handleIntent(intent: LoginIntent) {
        when (intent) {
            is LoginIntent.UsernameChanged -> setState {
                copy(username = intent.value, usernameError = null, invalidCredentials = false)
            }
            is LoginIntent.PasswordChanged -> setState {
                copy(password = intent.value, passwordError = null, invalidCredentials = false)
            }
            LoginIntent.Submit -> submit()
        }
    }

    private fun submit() {
        if (currentState.isLoading) return
        setState { copy(isLoading = true, invalidCredentials = false) }
        viewModelScope.launch {
            when (val result = login(currentState.username, currentState.password)) {
                LoginResult.Success -> {
                    setState { copy(isLoading = false) }
                    sendEffect(LoginEffect.LoggedIn)
                }
                is LoginResult.ValidationError -> setState {
                    copy(
                        isLoading = false,
                        usernameError = result.usernameError,
                        passwordError = result.passwordError,
                    )
                }
                LoginResult.InvalidCredentials -> setState {
                    copy(isLoading = false, invalidCredentials = true)
                }
            }
        }
    }
}
