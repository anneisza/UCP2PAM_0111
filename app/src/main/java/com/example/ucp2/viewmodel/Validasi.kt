package com.example.ucp2.viewmodel

import android.util.Patterns
import com.example.ucp2.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

import java.util.Calendar
data class FormHewanError(
    val nama: Int? = null,
    val jenis: Int? = null,
    val tanggal: Int? = null,
    val harga: Int? = null
) {
    val adaError: Boolean
        get() = nama != null || jenis != null || tanggal != null || harga != null

    // hapus error hanya di field yang sedang diubah
    fun bersihkan(lama: FormHewanState, baru: FormHewanState) = copy(
        nama = if (lama.nama != baru.nama) null else nama,
        jenis = if (lama.jenis != baru.jenis) null else jenis,
        tanggal = if (lama.tanggalLahir != baru.tanggalLahir) null else tanggal,
        harga = if (lama.harga != baru.harga) null else harga
    )
}

object Validasi {
    private val POLA_USERNAME = Regex("^[a-z0-9._]+$")
    const val HARGA_MINIMAL = 200_000
    fun email(v: String): Int? = when {
        v.isBlank() -> R.string.err_email_kosong
        !Patterns.EMAIL_ADDRESS.matcher(v.trim()).matches() -> R.string.err_email_format
        else -> null
    }

    // login: cukup tidak kosong, aturan panjang urusan server
    fun passwordLogin(v: String): Int? =
        if (v.isEmpty()) R.string.err_password_kosong else null

    fun passwordRegister(v: String): Int? = when {
        v.isEmpty() -> R.string.err_password_kosong
        v.length < 8 -> R.string.err_password_pendek
        else -> null
    }

    fun username(v: String): Int? = when {
        v.isBlank() -> R.string.err_username_kosong
        v.length < 3 -> R.string.err_username_pendek
        !POLA_USERNAME.matches(v) -> R.string.err_username_format
        else -> null
    }

    private val NAMA_REGEX = Regex("^[a-zA-Z0-9\\s._'-]+$")

    fun nama(v: String): Int? {
        val trimmed = v.trim()
        return when {
            trimmed.isEmpty() -> R.string.err_nama_kosong
            trimmed.length < 2 -> R.string.err_nama_pendek
            trimmed.length > 50 -> R.string.err_nama_panjang
            trimmed.none { it.isLetter() } -> R.string.err_nama_tanpa_huruf
            !NAMA_REGEX.matches(trimmed) -> R.string.err_nama_karakter
            else -> null
        }
    }


    fun jenis(v: String): Int? = when {
        v.isBlank() -> R.string.err_jenis_kosong
        v.trim().length > 255 -> R.string.err_jenis_panjang
        v.none { it.isLetter() } -> R.string.err_jenis_tanpa_huruf
        else -> null
    }

    fun harga(v: String): Int? = when {
        v.isBlank() -> R.string.err_harga_kosong
        v.toIntOrNull() == null -> R.string.err_harga_besar
        v.toInt() < HARGA_MINIMAL -> R.string.err_harga_minimal
        else -> null
    }

    fun tanggal(v: String): Int? = when {
        v.isBlank() -> R.string.err_tanggal_kosong
        v > hariIni() -> R.string.err_tanggal_masa_depan
        v < duaPuluhTahunLalu() -> R.string.err_tanggal_terlalu_lama
        else -> null
    }

    fun duaPuluhTahunLalu(): String {
        val c = Calendar.getInstance().apply { add(Calendar.YEAR, -20) }
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(c.time)
    }

    fun hariIni(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    fun form(f: FormHewanState) = FormHewanError(
        nama = nama(f.nama),
        jenis = jenis(f.jenis),
        tanggal = tanggal(f.tanggalLahir),
        harga = harga(f.harga)
    )
}