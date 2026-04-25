package com.example.placetogo_idn.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.placetogo_idn.domain.model.Place
import com.example.placetogo_idn.domain.model.PlaceCategory
import com.example.placetogo_idn.domain.model.PriceRange
import com.example.placetogo_idn.domain.usecase.GetPlacesByProvinceUseCase
import com.example.placetogo_idn.domain.usecase.ToggleBookmarkUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class SortOrder(val displayName: String) {
    RATING_DESC("Rating ↓"),
    NAME_ASC("Nama A-Z"),
    DISTANCE_ASC("Terdekat")
}

enum class ViewType { LIST, GRID }

data class PlaceListFilters(
    val selectedCategories: Set<PlaceCategory> = emptySet(),
    val selectedPriceRanges: Set<PriceRange> = emptySet(),
    val sortOrder: SortOrder = SortOrder.RATING_DESC,
    val viewType: ViewType = ViewType.LIST
)

class PlaceListViewModel(
    val provinceId: String,
    val provinceName: String,
    private val getPlacesByProvince: GetPlacesByProvinceUseCase,
    private val toggleBookmark: ToggleBookmarkUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Place>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Place>>> = _uiState.asStateFlow()

    private val _filters = MutableStateFlow(PlaceListFilters())
    val filters: StateFlow<PlaceListFilters> = _filters.asStateFlow()

    private val _allPlaces = MutableStateFlow<List<Place>>(emptyList())

    init {
        viewModelScope.launch {
            try {
                getPlacesByProvince(provinceId).collect { places ->
                    _allPlaces.value = places
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Gagal memuat tempat")
            }
        }
        viewModelScope.launch {
            combine(_allPlaces, _filters) { places, filters ->
                applyFilters(places, filters)
            }.collect { filtered ->
                _uiState.value = UiState.Success(filtered)
            }
        }
    }

    fun toggleCategory(category: PlaceCategory) {
        _filters.update { f ->
            val newSet = f.selectedCategories.toMutableSet()
            if (category in newSet) newSet.remove(category) else newSet.add(category)
            f.copy(selectedCategories = newSet)
        }
    }

    fun togglePriceRange(range: PriceRange) {
        _filters.update { f ->
            val newSet = f.selectedPriceRanges.toMutableSet()
            if (range in newSet) newSet.remove(range) else newSet.add(range)
            f.copy(selectedPriceRanges = newSet)
        }
    }

    fun setSortOrder(order: SortOrder) = _filters.update { it.copy(sortOrder = order) }
    fun toggleViewType() = _filters.update {
        it.copy(viewType = if (it.viewType == ViewType.LIST) ViewType.GRID else ViewType.LIST)
    }

    fun onBookmarkToggle(placeId: String) {
        viewModelScope.launch { toggleBookmark(placeId) }
    }

    private fun applyFilters(places: List<Place>, filters: PlaceListFilters): List<Place> {
        var result = places
        if (filters.selectedCategories.isNotEmpty())
            result = result.filter { it.category in filters.selectedCategories }
        if (filters.selectedPriceRanges.isNotEmpty())
            result = result.filter { it.priceRange in filters.selectedPriceRanges }
        result = when (filters.sortOrder) {
            SortOrder.RATING_DESC -> result.sortedByDescending { it.rating }
            SortOrder.NAME_ASC -> result.sortedBy { it.name }
            SortOrder.DISTANCE_ASC -> result.sortedBy { it.distanceKm }
        }
        return result
    }
}
