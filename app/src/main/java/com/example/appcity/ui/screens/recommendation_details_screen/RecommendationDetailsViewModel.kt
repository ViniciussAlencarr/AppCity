package com.example.appcity.ui.screens.recommendation_details_screen

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appcity.domain.usecases.GetRecommendationByIdUseCase
import com.example.appcity.domain.usecases.RecommendationNotFoundException
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecommendationDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getRecommendationByIdUseCase: GetRecommendationByIdUseCase
) : ViewModel() {
    private val recommendationId: String = checkNotNull(savedStateHandle["recommendationId"])

    private val _uiState = MutableStateFlow<RecommendationDetailsUiState>(RecommendationDetailsUiState.Loading)
    val uiState: StateFlow<RecommendationDetailsUiState> = _uiState.asStateFlow()

    init {
        fetchRecommendationDetails()
    }

    fun fetchRecommendationDetails() {
        viewModelScope.launch {
            _uiState.value = RecommendationDetailsUiState.Loading
            try {
                val recommendation = getRecommendationByIdUseCase(recommendationId)
                _uiState.value = RecommendationDetailsUiState.Success(recommendation)
            } catch (e: RecommendationNotFoundException) {
                _uiState.value = RecommendationDetailsUiState.Error("Recomendação não encontrada")
            } catch (e: Exception) {
                _uiState.value = RecommendationDetailsUiState.Error("Erro ao carregar detalhes")
            }
        }
    }
}