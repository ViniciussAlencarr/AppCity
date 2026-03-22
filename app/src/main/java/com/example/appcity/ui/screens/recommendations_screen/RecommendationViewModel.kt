package com.example.appcity.ui.screens.recommendations_screen

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appcity.domain.model.Recommendation
import com.example.appcity.domain.usecases.CityNotFoundException
import com.example.appcity.domain.usecases.GetRecommendationsByCityUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecommendationViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getRecommendationsByCityUseCase: GetRecommendationsByCityUseCase,
) : ViewModel() {
    private var cityId: String = checkNotNull(savedStateHandle["cityId"])

    private val _uiState = MutableStateFlow<RecommendationsUiState>(RecommendationsUiState.Loading)
    val uiState: StateFlow<RecommendationsUiState> = _uiState.asStateFlow()

    init {
        fetchRecommendationsByCity()
    }

    fun fetchRecommendationsByCity() {
        viewModelScope.launch {
            _uiState.value = RecommendationsUiState.Loading
            try {
                val recommendationList = getRecommendationsByCityUseCase(cityId)
                _uiState.value = if (recommendationList.isEmpty()) {
                    RecommendationsUiState.Empty
                } else
                    RecommendationsUiState.Success(recommendationList)
            } catch (e: CityNotFoundException) {
                _uiState.value =
                    RecommendationsUiState.Error("Cidade com o id $cityId não encontrada")
            } catch (e: Exception) {
                _uiState.value =
                    RecommendationsUiState.Error("Ocorreu um problema ao capturar as recomendações")
            }
        }
    }
}