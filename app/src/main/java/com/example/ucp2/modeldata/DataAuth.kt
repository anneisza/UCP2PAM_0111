package com.example.ucp2.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String
)

@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@Serializable
data class UserData(
    val id: String = "",
    val username: String = "",
    val email: String? = null,
    val createdAt: String? = null,
    val updatedAt: String? = null
)

@Serializable
data class RegisterResponse(
    val message: String? = null,
    val data: UserData? = null
)

@Serializable
data class LoginResponse(
    val message: String? = null,
    val token: String? = null,
    val user: UserData? = null
)