package com.example.placetogo_idn.domain.repository

import com.example.placetogo_idn.domain.model.Province
import kotlinx.coroutines.flow.Flow

interface ProvinceRepository {
    fun getAllProvinces(): Flow<List<Province>>
    suspend fun getProvinceById(id: String): Province?
    suspend fun seedIfEmpty()
}
