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
    val errors: FormHewanError = FormHewanError(),
    val error: String? = null,
    val berhasil: Boolean = false,
    val sesiHabis: Boolean = false,
    val alertValidasi: Boolean = false,
)

class EntryViewModel(
    private val repoHewan: RepositoryDataHewan,
    private val repoAuth: RepositoryAuth
) : ViewModel() {
    var uiState by mutableStateOf(EntryUiState())
        private set

    fun onFormChange(form: FormHewanState) {
        val s = uiState
        uiState = s.copy(form = form, errors = s.errors.bersihkan(s.form, form), error = null)
    }

    fun simpan() {
        val f = uiState.form
        val err = Validasi.form(f)
        if (err.adaError) {
            uiState = uiState.copy(errors = err, alertValidasi = true)
            return
        }
        val harga = f.harga.toInt()
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            val req = HewanRequest(
                nama = f.nama.trim(),
                jenis = f.jenis.trim(),
                tanggalLahir = f.tanggalLahir,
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
    fun tutupAlert() {
        uiState = uiState.copy(alertValidasi = false)
    }
}