package com.example.praktikum8.repositori

import com.example.ucp2.apiservice.ServiceApiHewan
import com.example.ucp2.modeldata.*
import com.example.ucp2.repositori.panggilApi

class RepositoryDataHewan(private val api: ServiceApiHewan) {
    suspend fun getAll() = panggilApi { api.getAll() }

    suspend fun getById(id: Int) = panggilApi { api.getById(id) }

    suspend fun create(req: HewanRequest) = panggilApi { api.create(req) }

    suspend fun update(id: Int, req: HewanRequest) = panggilApi { api.update(id, req) }

    suspend fun delete(id: Int) = panggilApi { api.delete(id) }
}