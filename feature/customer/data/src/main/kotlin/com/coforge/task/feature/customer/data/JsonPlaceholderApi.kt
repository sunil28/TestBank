package com.coforge.task.feature.customer.data

import kotlinx.serialization.Serializable
import retrofit2.http.GET

interface JsonPlaceholderApi {
    @GET("users")
    suspend fun getUsers(): List<UserDto>
}

@Serializable
data class UserDto(
    val id: Int,
    val name: String,
    val username: String,
    val email: String,
)
