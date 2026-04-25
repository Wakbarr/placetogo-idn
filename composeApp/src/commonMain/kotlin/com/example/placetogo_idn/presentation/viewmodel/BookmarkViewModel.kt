package com.example.placetogo_idn.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.placetogo_idn.domain.model.Place
import com.example.placetogo_idn.domain.model.PlaceCategory
import com.example.placetogo_idn.domain.usecase.GetBookmarksUseCase
import com.example.placetogo_idn.domain.usecase.ToggleBookmarkUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class BookmarkViewModel(
    private val getBookmarks: GetBookmarksUseCase,
    private val toggleBookmark: ToggleBookmarkUseCase
) : ViewModel() {

    private val _selectedCategory = MutableStateFlow<PlaceCategory?>(null)
    val selectedCategory: StateFlow<PlaceCategory?> = _selectedCategory.asStateFlow()

    private val _allBookmarks = MutableStateFlow<List<Place>>(emptyList())
    val filteredBookmarks: StateFlow<List<Place>> = combine(_allBookmarks, _selectedCategory) { all, cat ->
        if (cat == null) all else all.filter { it.category == cat }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _removedPlaceId = MutableSharedFlow<String>()
    val removedPlaceId: SharedFlow<String> = _removedPlaceId.asSharedFlow()

    init {
        viewModelScope.launch {
            getBookmarks().collect { _allBookmarks.value = it }
        }
    }

    fun selectCategory(category: PlaceCategory?) {
        _selectedCategory.value = category
    }

    fun removeBookmark(placeId: String) {
        viewModelScope.launch {
            toggleBookmark(placeId)
            _removedPlaceId.emit(placeId)
        }
    }
}
