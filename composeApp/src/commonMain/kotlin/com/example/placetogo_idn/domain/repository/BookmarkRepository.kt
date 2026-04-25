package com.example.placetogo_idn.domain.repository

import com.example.placetogo_idn.domain.model.Place
import kotlinx.coroutines.flow.Flow

interface BookmarkRepository {
    fun getBookmarks(): Flow<List<Place>>
    suspend fun isBookmarked(placeId: String): Boolean
    suspend fun addBookmark(placeId: String)
    suspend fun removeBookmark(placeId: String)
    suspend fun toggleBookmark(placeId: String): Boolean
}
