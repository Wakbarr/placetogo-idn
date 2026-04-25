package com.example.placetogo_idn.presentation.viewmodel

sealed class UiState<out T> {
    data object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

val <T> UiState<T>.isLoading get() = this is UiState.Loading
val <T> UiState<T>.isError get() = this is UiState.Error
fun <T> UiState<T>.dataOrNull(): T? = if (this is UiState.Success) data else null
