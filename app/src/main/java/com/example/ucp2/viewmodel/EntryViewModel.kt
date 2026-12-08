package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.HewanRequest
import com.example.ucp2.repositori.HasilApi
import com.example.ucp2.repositori.RepositoryAuth
import com.example.ucp2.repositori.RepositoryDataHewan
import kotlinx.coroutines.launch

data class FormHewanState(
    val nama: String = "",
    val jenis: String = "",
    val tanggalLahir: String = "",
    val harga: String = "",
    val status: String = "tersedia"
)

data class EntryUiState(
    val form: FormHewanState = FormHewanState(),
    val isLoading: Boolean = false,
    val fieldKosong: Boolean = false,
    val hargaInvalid: Boolean = false,
    val error: String? = null,
    val berhasil: Boolean = false,
    val sesiHabis: Boolean = false
)

class EntryViewModel(
    private val repoHewan: RepositoryDataHewan,
    private val repoAuth: RepositoryAuth
) : ViewModel() {
    var uiState by mutableStateOf(EntryUiState())
        private set

    fun onFormChange(form: FormHewanState) {
        uiState = uiState.copy(
            form = form,
            fieldKosong = false,
            hargaInvalid = false,
            error = null
        )
    }

    fun simpan() {
        val f = uiState.form
        if (f.nama.isBlank() || f.jenis.isBlank() || f.harga.isBlank()) {
            uiState = uiState.copy(fieldKosong = true)
            return
        }
        val harga = f.harga.toIntOrNull()
        if (harga == null) {
            uiState = uiState.copy(hargaInvalid = true)
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            val req = HewanRequest(
                nama = f.nama.trim(),
                jenis = f.jenis.trim(),
                tanggalLahir = f.tanggalLahir.ifBlank { null },
                harga = harga,
                status = f.status
            )
            when (val hasil = repoHewan.create(req)) {
                is HasilApi.Sukses -> uiState = uiState.copy(isLoading = false, berhasil = true)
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
}