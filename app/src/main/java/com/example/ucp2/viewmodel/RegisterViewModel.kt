package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.RegisterRequest
import com.example.ucp2.repositori.HasilApi
import com.example.ucp2.repositori.RepositoryAuth
import kotlinx.coroutines.launch

data class RegisterUiState(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val fieldKosong: Boolean = false,
    val error: String? = null,
    val berhasil: Boolean = false
)

class RegisterViewModel(private val repo: RepositoryAuth) : ViewModel() {
    var uiState by mutableStateOf(RegisterUiState())
        private set

    fun onUsernameChange(v: String) { uiState = uiState.copy(username = v, fieldKosong = false, error = null) }
    fun onEmailChange(v: String) { uiState = uiState.copy(email = v, fieldKosong = false, error = null) }
    fun onPasswordChange(v: String) { uiState = uiState.copy(password = v, fieldKosong = false, error = null) }

    fun register() {
        val s = uiState
        if (s.username.isBlank() || s.email.isBlank() || s.password.isBlank()) {
            uiState = s.copy(fieldKosong = true)
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            val hasil = repo.register(RegisterRequest(s.username.trim(), s.email.trim(), s.password))
            uiState = when (hasil) {
                is HasilApi.Sukses -> uiState.copy(isLoading = false, berhasil = true)
                is HasilApi.Gagal -> uiState.copy(isLoading = false, error = hasil.pesan)
            }
        }
    }
}