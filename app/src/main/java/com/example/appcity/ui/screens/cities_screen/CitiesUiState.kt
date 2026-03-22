package com.example.appcity.ui.screens.cities_screen

import com.example.appcity.domain.model.City

sealed interface CitiesUiState {
    object Loading : CitiesUiState
    data class Success(val cities: List<City>, val selectedCity: City?) : CitiesUiState
    data class Error(val message: String) : CitiesUiState
}