package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.LoginRequest
import com.example.ucp2.repositori.HasilApi
import com.example.ucp2.repositori.RepositoryAuth
import kotlinx.coroutines.launch

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val fieldKosong: Boolean = false,
    val error: String? = null,
    val berhasil: Boolean = false
)

class LoginViewModel(private val repo: RepositoryAuth) : ViewModel() {
    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onEmailChange(v: String) {
        uiState = uiState.copy(email = v, fieldKosong = false, error = null)
    }

    fun onPasswordChange(v: String) {
        uiState = uiState.copy(password = v, fieldKosong = false, error = null)
    }

    fun login() {
        val s = uiState
        if (s.email.isBlank() || s.password.isBlank()) {
            uiState = s.copy(fieldKosong = true)
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            val hasil = repo.login(LoginRequest(s.email.trim(), s.password))
            uiState = when (hasil) {
                is HasilApi.Sukses -> uiState.copy(isLoading = false, berhasil = true)
                is HasilApi.Gagal -> uiState.copy(isLoading = false, error = hasil.pesan)
            }
        }
    }
}