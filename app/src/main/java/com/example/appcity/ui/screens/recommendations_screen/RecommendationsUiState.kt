package com.example.appcity.ui.screens.recommendations_screen

import com.example.appcity.domain.model.Recommendation

sealed interface RecommendationsUiState {
    object Loading : RecommendationsUiState
    data class Success(val recommendations: List<Recommendation>) : RecommendationsUiState
    data class Error(val message: String) : RecommendationsUiState
    object Empty : RecommendationsUiState
}