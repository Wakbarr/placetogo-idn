package com.example.placetogo_idn.domain.usecase

import com.example.placetogo_idn.domain.model.Province
import com.example.placetogo_idn.domain.repository.ProvinceRepository
import kotlinx.coroutines.flow.Flow

class GetAllProvincesUseCase(private val repository: ProvinceRepository) {
    operator fun invoke(): Flow<List<Province>> = repository.getAllProvinces()
}

class GetProvinceByIdUseCase(private val repository: ProvinceRepository) {
    suspend operator fun invoke(id: String): Province? = repository.getProvinceById(id)
}
