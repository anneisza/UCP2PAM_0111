package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.Hewan
import com.example.ucp2.modeldata.dekode
import com.example.ucp2.repositori.HasilApi
import com.example.ucp2.repositori.RepositoryAuth
import com.example.ucp2.repositori.RepositoryDataHewan
import com.example.ucp2.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.launch

data class DetailUiState(
    val hewan: Hewan? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val dialogHapus: Boolean = false,
    val terhapus: Boolean = false,
    val sesiHabis: Boolean = false
)

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repoHewan: RepositoryDataHewan,
    private val repoAuth: RepositoryAuth
) : ViewModel() {
    private val id: Int = checkNotNull(savedStateHandle[DestinasiDetail.ID_ARG])

    var uiState by mutableStateOf(DetailUiState())
        private set

    fun muat() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            when (val hasil = repoHewan.getById(id)) {
                is HasilApi.Sukses -> uiState = uiState.copy(
                    isLoading = false,
                    hewan = hasil.data.data?.dekode()
                )
                is HasilApi.Gagal -> tanganiGagal(hasil)
            }
        }
    }

    fun tampilDialogHapus(tampil: Boolean) {
        uiState = uiState.copy(dialogHapus = tampil)
    }

    fun hapus() {
        viewModelScope.launch {
            uiState = uiState.copy(dialogHapus = false, isLoading = true, error = null)
            when (val hasil = repoHewan.delete(id)) {
                is HasilApi.Sukses -> uiState = uiState.copy(isLoading = false, terhapus = true)
                is HasilApi.Gagal -> tanganiGagal(hasil)
            }
        }
    }

    private fun tanganiGagal(hasil: HasilApi.Gagal) {
        if (hasil.tokenTidakValid) {
            repoAuth.logout()
            uiState = uiState.copy(isLoading = false, sesiHabis = true)
        } else {
            uiState = uiState.copy(isLoading = false, error = hasil.pesan)
        }
    }
}