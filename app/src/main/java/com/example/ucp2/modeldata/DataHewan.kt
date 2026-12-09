package com.example.ucp2.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse<T>(
    val success: Boolean = false,
    val message: String? = null,
    val data: T? = null
)

@Serializable
data class Hewan(
    val id: Int = 0,
    val nama: String = "",
    val jenis: String = "",
    @SerialName("tanggal_lahir") val tanggalLahir: String? = null,
    val harga: Int = 0,
    val status: String = "tersedia",
    val createdAt: String? = null,
    val updatedAt: String? = null
)

@Serializable
data class HewanRequest(
    val nama: String,
    val jenis: String,
    @SerialName("tanggal_lahir") val tanggalLahir: String? = null,
    val harga: Int,
    val status: String
)

fun String.dekodeHtml(): String = this
    .replace("&lt;", "<")
    .replace("&gt;", ">")
    .replace("&quot;", "\"")
    .replace("&#x27;", "'")
    .replace("&#x2F;", "/")
    .replace("&#x5C;", "\\")
    .replace("&#96;", "`")
    .replace("&amp;", "&") // wajib paling akhir

fun Hewan.dekode() = copy(nama = nama.dekodeHtml(), jenis = jenis.dekodeHtml())

@Serializable
data class PesanResponse(
    val success: Boolean = false,
    val message: String? = null
)