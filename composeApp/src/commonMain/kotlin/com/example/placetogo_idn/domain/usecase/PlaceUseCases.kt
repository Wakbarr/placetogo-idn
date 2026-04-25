package com.example.placetogo_idn.domain.usecase

import com.example.placetogo_idn.domain.model.Place
import com.example.placetogo_idn.domain.model.PlaceCategory
import com.example.placetogo_idn.domain.repository.PlaceRepository
import kotlinx.coroutines.flow.Flow

class GetPlacesByProvinceUseCase(private val repository: PlaceRepository) {
    operator fun invoke(provinceId: String): Flow<List<Place>> =
        repository.getPlacesByProvince(provinceId)
}

class GetPopularPlacesUseCase(private val repository: PlaceRepository) {
    operator fun invoke(limit: Long = 10): Flow<List<Place>> =
        repository.getPopularPlaces(limit)
}

class GetSuggestedPlacesUseCase(private val repository: PlaceRepository) {
    operator fun invoke(limit: Long = 6): Flow<List<Place>> =
        repository.getPopularPlaces(limit)
}

class SearchPlacesUseCase(private val repository: PlaceRepository) {
    operator fun invoke(query: String): Flow<List<Place>> =
        repository.searchPlaces(query)
}

class GetSimilarPlacesUseCase(private val repository: PlaceRepository) {
    operator fun invoke(category: PlaceCategory, excludeId: String): Flow<List<Place>> =
        repository.getSimilarPlaces(category, excludeId)
}

class GetPlaceByIdUseCase(private val repository: PlaceRepository) {
    suspend operator fun invoke(id: String): Place? = repository.getPlaceById(id)
}
