package com.example.placetogo_idn.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.placetogo_idn.domain.model.Place
import com.example.placetogo_idn.domain.model.Review
import com.example.placetogo_idn.domain.usecase.GetPlaceByIdUseCase
import com.example.placetogo_idn.domain.usecase.GetSimilarPlacesUseCase
import com.example.placetogo_idn.domain.usecase.ToggleBookmarkUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class PlaceDetailUiData(
    val place: Place,
    val reviews: List<Review> = emptyList(),
    val similarPlaces: List<Place> = emptyList()
)

class PlaceDetailViewModel(
    private val placeId: String,
    private val getPlaceById: GetPlaceByIdUseCase,
    private val getSimilarPlaces: GetSimilarPlacesUseCase,
    private val toggleBookmark: ToggleBookmarkUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<PlaceDetailUiData>>(UiState.Loading)
    val uiState: StateFlow<UiState<PlaceDetailUiData>> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val place = getPlaceById(placeId)
                if (place == null) {
                    _uiState.value = UiState.Error("Tempat tidak ditemukan")
                    return@launch
                }
                getSimilarPlaces(place.category, placeId).collect { similar ->
                    _uiState.value = UiState.Success(
                        PlaceDetailUiData(place = place, similarPlaces = similar)
                    )
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Gagal memuat detail")
            }
        }
    }

    fun onBookmarkToggle() {
        viewModelScope.launch {
            val newState = toggleBookmark(placeId)
            val current = _uiState.value
            if (current is UiState.Success) {
                _uiState.value = current.copy(
                    data = current.data.copy(
                        place = current.data.place.copy(isBookmarked = newState)
                    )
                )
            }
        }
    }
}
