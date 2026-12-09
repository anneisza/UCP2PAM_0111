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
    val usernameError: Int? = null,
    val emailError: Int? = null,
    val passwordError: Int? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val berhasil: Boolean = false,
    val alertValidasi: Boolean = false
)

class RegisterViewModel(private val repo: RepositoryAuth) : ViewModel() {
    var uiState by mutableStateOf(RegisterUiState())
        private set

    fun onUsernameChange(v: String) { uiState = uiState.copy(username = v, usernameError = null, error = null) }
    fun onEmailChange(v: String) { uiState = uiState.copy(email = v, emailError = null, error = null) }
    fun onPasswordChange(v: String) { uiState = uiState.copy(password = v, passwordError = null, error = null) }

    fun register() {
        val s = uiState
        val uErr = Validasi.username(s.username)
        val eErr = Validasi.email(s.email)
        val pErr = Validasi.passwordRegister(s.password)


        if (uErr != null || eErr != null || pErr != null) {
            uiState = s.copy(
                usernameError = uErr,
                emailError = eErr,
                passwordError = pErr,
                alertValidasi = true
            )
            return
        }

        viewModelScope.launch {
            uiState = s.copy(isLoading = true, error = null)
            val hasil = repo.register(RegisterRequest(s.username.trim(), s.email.trim(), s.password))
            uiState = when (hasil) {
                is HasilApi.Sukses -> uiState.copy(isLoading = false, berhasil = true)
                is HasilApi.Gagal -> uiState.copy(isLoading = false, error = hasil.pesan)
            }
        }
    }

    fun tutupAlert() {
        uiState = uiState.copy(alertValidasi = false)
    }
}