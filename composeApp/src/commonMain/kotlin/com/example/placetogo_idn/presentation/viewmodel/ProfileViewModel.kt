package com.example.placetogo_idn.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.placetogo_idn.data.local.settings.AppSettings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ProfileUiState(
    val userName: String = "Traveler",
    val isDarkMode: Boolean = false,
    val bookmarkCount: Int = 0,
    val provinceCount: Int = 0,
    val reviewCount: Int = 0
)

class ProfileViewModel(
    private val settings: AppSettings
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        loadSettings()
    }

    private fun loadSettings() {
        _uiState.value = ProfileUiState(
            userName = settings.userName,
            isDarkMode = settings.isDarkMode
        )
    }

    fun toggleDarkMode() {
        val newValue = !_uiState.value.isDarkMode
        settings.isDarkMode = newValue
        _uiState.value = _uiState.value.copy(isDarkMode = newValue)
    }

    fun updateUserName(name: String) {
        settings.userName = name
        _uiState.value = _uiState.value.copy(userName = name)
    }
}
