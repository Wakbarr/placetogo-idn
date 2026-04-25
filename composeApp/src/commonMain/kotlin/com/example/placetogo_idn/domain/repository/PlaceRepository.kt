package com.example.placetogo_idn.domain.repository

import com.example.placetogo_idn.domain.model.Place
import com.example.placetogo_idn.domain.model.PlaceCategory
import kotlinx.coroutines.flow.Flow

interface PlaceRepository {
    fun getPlacesByProvince(provinceId: String): Flow<List<Place>>
    fun getPlacesByCategory(category: PlaceCategory): Flow<List<Place>>
    fun getPopularPlaces(limit: Long = 10): Flow<List<Place>>
    fun searchPlaces(query: String): Flow<List<Place>>
    fun getSimilarPlaces(category: PlaceCategory, excludeId: String): Flow<List<Place>>
    suspend fun getPlaceById(id: String): Place?
    suspend fun seedIfEmpty()
}
