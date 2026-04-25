package com.example.placetogo_idn.data.repository

import com.example.placetogo_idn.data.local.db.PlaceToGoDatabase
import com.example.placetogo_idn.domain.model.Place
import com.example.placetogo_idn.domain.model.PlaceCategory
import com.example.placetogo_idn.domain.model.PriceRange
import com.example.placetogo_idn.domain.repository.BookmarkRepository
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class BookmarkRepositoryImpl(private val db: PlaceToGoDatabase) : BookmarkRepository {

    private val queries = db.placeToGoDatabaseQueries

    override fun getBookmarks(): Flow<List<Place>> {
        return queries.selectBookmarks()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { list ->
                list.map { row ->
                    Place(
                        id = row.id,
                        provinceId = row.provinceId,
                        name = row.name,
                        category = PlaceCategory.valueOf(row.category),
                        description = row.description,
                        address = row.address,
                        latitude = row.latitude,
                        longitude = row.longitude,
                        imageUrl = row.imageUrl,
                        rating = row.rating.toFloat(),
                        reviewCount = row.reviewCount.toInt(),
                        priceRange = PriceRange.valueOf(row.priceRange),
                        distanceKm = row.distanceKm,
                        isBookmarked = true,
                        tags = if (row.tags.isBlank()) emptyList() else row.tags.split(",")
                    )
                }
            }
    }

    override suspend fun isBookmarked(placeId: String): Boolean = withContext(Dispatchers.IO) {
        queries.isBookmarked(placeId).executeAsOne() > 0
    }

    override suspend fun addBookmark(placeId: String): Unit = withContext(Dispatchers.IO) {
        queries.insertBookmark(placeId, currentTimeMillis())
    }

    override suspend fun removeBookmark(placeId: String): Unit = withContext(Dispatchers.IO) {
        queries.deleteBookmark(placeId)
    }

    override suspend fun toggleBookmark(placeId: String): Boolean = withContext(Dispatchers.IO) {
        val bookmarked = isBookmarked(placeId)
        if (bookmarked) {
            removeBookmark(placeId)
            false
        } else {
            addBookmark(placeId)
            true
        }
    }
}

expect fun currentTimeMillis(): Long
