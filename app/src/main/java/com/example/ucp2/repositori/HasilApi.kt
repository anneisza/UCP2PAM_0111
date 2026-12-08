package com.example.ucp2.repositori

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import retrofit2.Response
import java.io.IOException

sealed class HasilApi<out T> {
    data class Sukses<T>(val data: T) : HasilApi<T>()
    data class Gagal(val pesan: String, val kode: Int = 0) : HasilApi<Nothing>() {
        val tokenTidakValid: Boolean get() = kode == 401 || kode == 403
    }
}

@Serializable
private data class ErrorBody(val message: String? = null)

private val jsonError = Json { ignoreUnknownKeys = true }

suspend fun <T> panggilApi(block: suspend () -> Response<T>): HasilApi<T> {
    return try {
        val res = block()
        if (res.isSuccessful) {
            val body = res.body()
            if (body != null) HasilApi.Sukses(body)
            else HasilApi.Gagal("Respons kosong dari server", res.code())
        } else {
            val pesan = res.errorBody()?.string()?.let {
                runCatching { jsonError.decodeFromString<ErrorBody>(it).message }.getOrNull()
            } ?: "Terjadi kesalahan (${res.code()})"
            HasilApi.Gagal(pesan, res.code())
        }
    } catch (e: IOException) {
        HasilApi.Gagal("Gagal terhubung ke server")
    } catch (e: Exception) {
        HasilApi.Gagal(e.message ?: "Terjadi kesalahan")
    }
}