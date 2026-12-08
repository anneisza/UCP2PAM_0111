package com.example.ucp2.repositori

import android.content.Context
import com.example.praktikum8.repositori.RepositoryDataHewan
import com.example.ucp2.apiservice.ServiceApiAuth
import com.example.ucp2.apiservice.ServiceApiHewan
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

interface ContainerApp {
    val tokenManager: TokenManager
    val repositoryAuth: RepositoryAuth
    val repositoryDataHewan: RepositoryDataHewan
}

class DefaultContainerApp(context: Context) : ContainerApp {
    // emulator: 10.0.2.2. HP fisik: ganti IP laptop, contoh 192.168.x.x
    private val baseurl = "http://10.0.2.2:3000/api/v1/"

    override val tokenManager = TokenManager(context)

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val klien = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(tokenManager))
        .addInterceptor(logging)
        .build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseurl)
        .addConverterFactory(
            Json {
                ignoreUnknownKeys = true
                isLenient = true
            }.asConverterFactory("application/json".toMediaType())
        )
        .client(klien)
        .build()

    private val serviceAuth: ServiceApiAuth by lazy {
        retrofit.create(ServiceApiAuth::class.java)
    }

    private val serviceHewan: ServiceApiHewan by lazy {
        retrofit.create(ServiceApiHewan::class.java)
    }

    override val repositoryAuth: RepositoryAuth by lazy {
        RepositoryAuth(serviceAuth, tokenManager)
    }

    override val repositoryDataHewan: RepositoryDataHewan by lazy {
        RepositoryDataHewan(serviceHewan)
    }
}