package com.example.placetogo_idn.domain.usecase

import com.example.placetogo_idn.domain.model.Place
import com.example.placetogo_idn.domain.repository.BookmarkRepository
import kotlinx.coroutines.flow.Flow

class GetBookmarksUseCase(private val repository: BookmarkRepository) {
    operator fun invoke(): Flow<List<Place>> = repository.getBookmarks()
}

class ToggleBookmarkUseCase(private val repository: BookmarkRepository) {
    suspend operator fun invoke(placeId: String): Boolean = repository.toggleBookmark(placeId)
}

class IsBookmarkedUseCase(private val repository: BookmarkRepository) {
    suspend operator fun invoke(placeId: String): Boolean = repository.isBookmarked(placeId)
}
