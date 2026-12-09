package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.HewanRequest
import com.example.ucp2.modeldata.dekodeHtml
import com.example.ucp2.repositori.HasilApi
import com.example.ucp2.repositori.RepositoryAuth
import com.example.ucp2.repositori.RepositoryDataHewan
import com.example.ucp2.uicontroller.route.DestinasiEdit
import kotlinx.coroutines.launch

data class EditUiState(
    val form: FormHewanState = FormHewanState(),
    val isLoading: Boolean = false,
    val errors: FormHewanError = FormHewanError(),
    val error: String? = null,
    val berhasil: Boolean = false,
    val sesiHabis: Boolean = false,
    val alertValidasi: Boolean = false,
)

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repoHewan: RepositoryDataHewan,
    private val repoAuth: RepositoryAuth
) : ViewModel() {
    private val id: Int = checkNotNull(savedStateHandle[DestinasiEdit.ID_ARG])

    var uiState by mutableStateOf(EditUiState())
        private set

    init {
        muat()
    }

    fun muat() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)
            when (val hasil = repoHewan.getById(id)) {
                is HasilApi.Sukses -> {
                    val h = hasil.data.data
                    uiState = if (h == null) {
                        uiState.copy(isLoading = false, error = "Data tidak ditemukan")
                    } else {
                        uiState.copy(
                            isLoading = false,
                            form = FormHewanState(
                                nama = h.nama.dekodeHtml(),
                                jenis = h.jenis.dekodeHtml(),
                                tanggalLahir = h.tanggalLahir.orEmpty(),
                                harga = h.harga.toString(),
                                status = h.status
                            )
                        )
                    }
                }
                is HasilApi.Gagal -> tanganiGagal(hasil)
            }
        }
    }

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
            when (val hasil = repoHewan.update(id, req)) {
                is HasilApi.Sukses -> uiState = uiState.copy(isLoading = false, berhasil = true)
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
    fun tutupAlert() {
        uiState = uiState.copy(alertValidasi = false)
    }
}