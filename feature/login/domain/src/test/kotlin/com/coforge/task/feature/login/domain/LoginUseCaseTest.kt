package com.coforge.task.feature.login.domain

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class LoginUseCaseTest {

    private class FakeAuthRepository(private val accept: Boolean) : AuthRepository {
        var calls = 0
        override suspend fun authenticate(username: String, password: String): Boolean {
            calls++
            return accept
        }
    }

    private class FakeSessionManager : SessionManager {
        private val current = MutableStateFlow<Session?>(null)
        override val session: StateFlow<Session?> = current
        override fun start(session: Session) { current.value = session }
        override fun end() { current.value = null }
    }

    @Test
    fun validCredentials_startSession() = runTest {
        val sessions = FakeSessionManager()
        val useCase = LoginUseCase(FakeAuthRepository(accept = true), sessions)

        val result = useCase("  testuser ", "Password123")

        assertEquals(LoginResult.Success, result)
        assertEquals(Session("testuser"), sessions.session.value)
    }

    @Test
    fun blankInput_returnsRequiredErrors_withoutCallingRepository() = runTest {
        val auth = FakeAuthRepository(accept = true)
        val useCase = LoginUseCase(auth, FakeSessionManager())

        val result = useCase("   ", "")

        assertEquals(
            LoginResult.ValidationError(LoginFieldError.Required, LoginFieldError.Required),
            result,
        )
        assertEquals(0, auth.calls)
    }
}
