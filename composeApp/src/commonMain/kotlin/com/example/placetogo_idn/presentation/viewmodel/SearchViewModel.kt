package com.example.placetogo_idn.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.placetogo_idn.data.local.settings.AppSettings
import com.example.placetogo_idn.domain.model.Place
import com.example.placetogo_idn.domain.usecase.SearchPlacesUseCase
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

@OptIn(FlowPreview::class)
class SearchViewModel(
    private val searchPlaces: SearchPlacesUseCase,
    private val settings: AppSettings
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _searchResults = MutableStateFlow<UiState<List<Place>>>(UiState.Success(emptyList()))
    val searchResults: StateFlow<UiState<List<Place>>> = _searchResults.asStateFlow()

    private val _recentSearches = MutableStateFlow<List<String>>(emptyList())
    val recentSearches: StateFlow<List<String>> = _recentSearches.asStateFlow()

    init {
        loadRecentSearches()
        viewModelScope.launch {
            _query
                .debounce(300)
                .filter { it.length >= 2 }
                .distinctUntilChanged()
                .collect { q ->
                    _searchResults.value = UiState.Loading
                    try {
                        searchPlaces(q).collect { results ->
                            _searchResults.value = UiState.Success(results)
                        }
                    } catch (e: Exception) {
                        _searchResults.value = UiState.Error(e.message ?: "Gagal mencari")
                    }
                }
        }
    }

    fun updateQuery(q: String) {
        _query.value = q
        if (q.isBlank()) _searchResults.value = UiState.Success(emptyList())
    }

    fun saveRecentSearch(query: String) {
        if (query.isBlank()) return
        val current = _recentSearches.value.toMutableList()
        current.remove(query)
        current.add(0, query)
        val trimmed = current.take(10)
        _recentSearches.value = trimmed
        settings.recentSearches = Json.encodeToString(trimmed)
    }

    fun removeRecentSearch(query: String) {
        val updated = _recentSearches.value.filter { it != query }
        _recentSearches.value = updated
        settings.recentSearches = Json.encodeToString(updated)
    }

    fun clearAllRecentSearches() {
        _recentSearches.value = emptyList()
        settings.recentSearches = "[]"
    }

    private fun loadRecentSearches() {
        try {
            _recentSearches.value = Json.decodeFromString(settings.recentSearches)
        } catch (_: Exception) {
            _recentSearches.value = emptyList()
        }
    }
}
