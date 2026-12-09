package com.example.ucp2.apiservice

import com.example.ucp2.modeldata.ApiResponse
import com.example.ucp2.modeldata.Hewan
import com.example.ucp2.modeldata.HewanRequest
import com.example.ucp2.modeldata.PesanResponse
import retrofit2.Response
import retrofit2.http.*

interface ServiceApiHewan {
    @GET("hewan")
    suspend fun getAll(): Response<ApiResponse<List<Hewan>>>

    @GET("hewan/{id}")
    suspend fun getById(@Path("id") id: Int): Response<ApiResponse<Hewan>>

    @POST("hewan")
    suspend fun create(@Body body: HewanRequest): Response<ApiResponse<Hewan>>

    @PUT("hewan/{id}")
    suspend fun update(@Path("id") id: Int, @Body body: HewanRequest): Response<ApiResponse<Hewan>>

    @DELETE("hewan/{id}")
    suspend fun delete(@Path("id") id: Int): Response<PesanResponse>
}