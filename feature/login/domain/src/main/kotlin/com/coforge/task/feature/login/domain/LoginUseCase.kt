package com.coforge.task.feature.login.domain

enum class LoginFieldError { Required }

sealed interface LoginResult {
    data object Success : LoginResult
    data class ValidationError(
        val usernameError: LoginFieldError?,
        val passwordError: LoginFieldError?,
    ) : LoginResult
    data object InvalidCredentials : LoginResult
}

class LoginUseCase(
    private val authRepository: AuthRepository,
    private val sessionManager: SessionManager,
) {
    suspend operator fun invoke(username: String, password: String): LoginResult {
        val name = username.trim()
        val usernameError = if (name.isEmpty()) LoginFieldError.Required else null
        val passwordError = if (password.isEmpty()) LoginFieldError.Required else null
        if (usernameError != null || passwordError != null) {
            return LoginResult.ValidationError(usernameError, passwordError)
        }
        if (!authRepository.authenticate(name, password)) return LoginResult.InvalidCredentials
        sessionManager.start(Session(name))
        return LoginResult.Success
    }
}
