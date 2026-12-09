package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.Hewan
import com.example.ucp2.modeldata.dekode
import com.example.ucp2.repositori.HasilApi
import com.example.ucp2.repositori.RepositoryAuth
import com.example.ucp2.repositori.RepositoryDataHewan
import kotlinx.coroutines.launch

data class HomeUiState(
    val daftar: List<Hewan> = emptyList(),
    val query: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val sesiHabis: Boolean = false
) {
    val daftarTampil: List<Hewan>
        get() = if (query.isBlank()) daftar else daftar.filter {
            it.nama.contains(query, ignoreCase = true) ||
                    it.jenis.contains(query, ignoreCase = true)
        }
}

class HomeViewModel(
    private val repoHewan: RepositoryDataHewan,
    private val repoAuth: RepositoryAuth
) : ViewModel() {
    var uiState by mutableStateOf(HomeUiState())
        private set

    fun onQueryChange(v: String) {
        uiState = uiState.copy(query = v)
    }

    fun muat() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            when (val hasil = repoHewan.getAll()) {
                is HasilApi.Sukses -> uiState = uiState.copy(
                    isLoading = false,
                    daftar = hasil.data.data.orEmpty().map { it.dekode() }
                )
                is HasilApi.Gagal -> {
                    if (hasil.tokenTidakValid) {
                        repoAuth.logout()
                        uiState = uiState.copy(isLoading = false, sesiHabis = true)
                    } else {
                        uiState = uiState.copy(isLoading = false, error = hasil.pesan)
                    }
                }
            }
        }
    }

    fun logout() {
        repoAuth.logout()
        uiState = uiState.copy(sesiHabis = true)
    }
}