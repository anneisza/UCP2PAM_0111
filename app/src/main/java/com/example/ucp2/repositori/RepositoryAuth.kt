package com.example.ucp2.repositori

import com.example.ucp2.apiservice.ServiceApiAuth
import com.example.ucp2.modeldata.*

class RepositoryAuth(
    private val api: ServiceApiAuth,
    private val tokenManager: TokenManager
) {
    suspend fun register(req: RegisterRequest): HasilApi<RegisterResponse> =
        panggilApi { api.register(req) }

    suspend fun login(req: LoginRequest): HasilApi<LoginResponse> {
        val hasil = panggilApi { api.login(req) }
        if (hasil is HasilApi.Sukses) {
            val token = hasil.data.token
            if (token.isNullOrBlank()) return HasilApi.Gagal("Token tidak diterima")
            tokenManager.simpanToken(token, hasil.data.user?.username)
        }
        return hasil
    }

    fun logout() = tokenManager.hapusToken()

    fun sudahLogin(): Boolean = tokenManager.sudahLogin()

    fun username(): String? = tokenManager.ambilUsername()
}