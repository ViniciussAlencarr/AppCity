package com.example.appcity.ui.screens.cities_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appcity.domain.model.City
import com.example.appcity.domain.usecases.GetCitiesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CitiesViewModel @Inject constructor(
    private val getCitiesUseCase: GetCitiesUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<CitiesUiState>(CitiesUiState.Loading)
    val uiState: StateFlow<CitiesUiState> = _uiState.asStateFlow()

    init {
        loadCities()
    }

    fun resetCitySelection() {
        _uiState.update { currentState ->
            if (currentState is CitiesUiState.Success) {
                currentState.copy(selectedCity = null)
            } else {
                currentState
            }
        }
    }

    fun onCitySelected(city: City) {
        val currentState = _uiState.value
        if (currentState is CitiesUiState.Success) {
            _uiState.value = currentState.copy(selectedCity = city)
        }
    }

    private fun loadCities() {
        viewModelScope.launch {
            _uiState.value = CitiesUiState.Loading
            try {
                val citiesList = getCitiesUseCase()
                val firstCity = citiesList.firstOrNull()
                _uiState.value = CitiesUiState.Success(citiesList, selectedCity = firstCity)
            } catch (e: Exception) {
                _uiState.value = CitiesUiState.Error("Ocorreu um problema ao capturar as cidades")
            }
        }
    }
}