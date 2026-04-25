package com.example.placetogo_idn.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.placetogo_idn.domain.model.Place
import com.example.placetogo_idn.domain.model.Province
import com.example.placetogo_idn.domain.usecase.GetAllProvincesUseCase
import com.example.placetogo_idn.domain.usecase.GetPopularPlacesUseCase
import com.example.placetogo_idn.domain.usecase.GetSuggestedPlacesUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class HomeUiData(
    val provinces: List<Province> = emptyList(),
    val popularPlaces: List<Place> = emptyList(),
    val suggestedPlaces: List<Place> = emptyList()
)

class HomeViewModel(
    private val getProvinces: GetAllProvincesUseCase,
    private val getPopular: GetPopularPlacesUseCase,
    private val getSuggested: GetSuggestedPlacesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<HomeUiData>>(UiState.Loading)
    val uiState: StateFlow<UiState<HomeUiData>> = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                combine(
                    getProvinces(),
                    getPopular(8),
                    getSuggested(6)
                ) { provinces, popular, suggested ->
                    HomeUiData(provinces, popular, suggested)
                }.collect { data ->
                    _uiState.value = UiState.Success(data)
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Gagal memuat data")
            }
        }
    }
}
