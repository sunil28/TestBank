package com.coforge.task.feature.login.data

import com.coforge.task.feature.login.domain.AuthRepository
import kotlinx.coroutines.delay
import javax.inject.Inject

/** Mock check only. The assessment asks for no real authentication. */
class MockAuthRepository @Inject constructor() : AuthRepository {
    override suspend fun authenticate(username: String, password: String): Boolean {
        delay(400)
        return username == "testuser" && password == "Password123"
    }
}
