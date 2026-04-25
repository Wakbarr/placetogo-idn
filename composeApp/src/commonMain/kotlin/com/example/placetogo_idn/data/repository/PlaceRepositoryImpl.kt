package com.example.placetogo_idn.data.repository

import com.example.placetogo_idn.data.local.SeedData
import com.example.placetogo_idn.data.local.db.PlaceToGoDatabase
import com.example.placetogo_idn.domain.model.Place
import com.example.placetogo_idn.domain.model.PlaceCategory
import com.example.placetogo_idn.domain.model.PriceRange
import com.example.placetogo_idn.domain.repository.PlaceRepository
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class PlaceRepositoryImpl(private val db: PlaceToGoDatabase) : PlaceRepository {

    private val queries = db.placeToGoDatabaseQueries

    override fun getPlacesByProvince(provinceId: String): Flow<List<Place>> {
        return queries.selectByProvince(provinceId)
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { list -> list.map { row -> mapRowToPlace(row.id, row.provinceId, row.name, row.category, row.description, row.address, row.latitude, row.longitude, row.imageUrl, row.rating, row.reviewCount, row.priceRange, row.distanceKm, row.tags, row.isBookmarked) } }
    }

    override fun getPlacesByCategory(category: PlaceCategory): Flow<List<Place>> {
        return queries.selectByCategory(category.name)
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { list -> list.map { row -> mapRowToPlace(row.id, row.provinceId, row.name, row.category, row.description, row.address, row.latitude, row.longitude, row.imageUrl, row.rating, row.reviewCount, row.priceRange, row.distanceKm, row.tags, row.isBookmarked) } }
    }

    override fun getPopularPlaces(limit: Long): Flow<List<Place>> {
        return queries.selectPopularPlaces(limit)
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { list -> list.map { row -> mapRowToPlace(row.id, row.provinceId, row.name, row.category, row.description, row.address, row.latitude, row.longitude, row.imageUrl, row.rating, row.reviewCount, row.priceRange, row.distanceKm, row.tags, row.isBookmarked) } }
    }

    override fun searchPlaces(query: String): Flow<List<Place>> {
        return queries.searchByName(query)
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { list -> list.map { row -> mapRowToPlace(row.id, row.provinceId, row.name, row.category, row.description, row.address, row.latitude, row.longitude, row.imageUrl, row.rating, row.reviewCount, row.priceRange, row.distanceKm, row.tags, row.isBookmarked) } }
    }

    override fun getSimilarPlaces(category: PlaceCategory, excludeId: String): Flow<List<Place>> {
        return queries.selectSimilarPlaces(category.name, excludeId)
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { list -> list.map { row -> mapRowToPlace(row.id, row.provinceId, row.name, row.category, row.description, row.address, row.latitude, row.longitude, row.imageUrl, row.rating, row.reviewCount, row.priceRange, row.distanceKm, row.tags, row.isBookmarked) } }
    }

    override suspend fun getPlaceById(id: String): Place? = withContext(Dispatchers.IO) {
        queries.selectPlaceById(id).executeAsOneOrNull()?.let { row ->
            mapRowToPlace(row.id, row.provinceId, row.name, row.category, row.description, row.address, row.latitude, row.longitude, row.imageUrl, row.rating, row.reviewCount, row.priceRange, row.distanceKm, row.tags, row.isBookmarked)
        }
    }

    override suspend fun seedIfEmpty() = withContext(Dispatchers.IO) {
        val count = queries.selectPopularPlaces(1).executeAsList().size
        if (count == 0) {
            SeedData.places.forEach { place ->
                queries.insertPlace(
                    id = place.id,
                    provinceId = place.provinceId,
                    name = place.name,
                    category = place.category.name,
                    description = place.description,
                    address = place.address,
                    latitude = place.latitude,
                    longitude = place.longitude,
                    imageUrl = place.imageUrl,
                    rating = place.rating.toDouble(),
                    reviewCount = place.reviewCount.toLong(),
                    priceRange = place.priceRange.name,
                    distanceKm = place.distanceKm,
                    tags = place.tags.joinToString(",")
                )
            }
        }
    }

    private fun mapRowToPlace(
        id: String, provinceId: String, name: String, category: String,
        description: String, address: String, latitude: Double, longitude: Double,
        imageUrl: String, rating: Double, reviewCount: Long, priceRange: String,
        distanceKm: Double, tags: String, isBookmarked: Long
    ) = Place(
        id = id, provinceId = provinceId, name = name,
        category = PlaceCategory.valueOf(category),
        description = description, address = address,
        latitude = latitude, longitude = longitude, imageUrl = imageUrl,
        rating = rating.toFloat(), reviewCount = reviewCount.toInt(),
        priceRange = PriceRange.valueOf(priceRange),
        distanceKm = distanceKm,
        isBookmarked = isBookmarked == 1L,
        tags = if (tags.isBlank()) emptyList() else tags.split(",")
    )
}
