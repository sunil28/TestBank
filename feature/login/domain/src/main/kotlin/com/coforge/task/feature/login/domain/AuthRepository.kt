package com.coforge.task.feature.login.domain

interface AuthRepository {
    suspend fun authenticate(username: String, password: String): Boolean
}
