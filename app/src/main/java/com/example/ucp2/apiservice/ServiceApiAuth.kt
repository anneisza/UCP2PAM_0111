package com.example.ucp2.apiservice

import com.example.ucp2.modeldata.LoginRequest
import com.example.ucp2.modeldata.LoginResponse
import com.example.ucp2.modeldata.RegisterRequest
import com.example.ucp2.modeldata.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ServiceApiAuth {
    @POST("auth/register")
    suspend fun register(@Body body: RegisterRequest): Response<RegisterResponse>

    @POST("auth/login")
    suspend fun login(@Body body: LoginRequest): Response<LoginResponse>
}