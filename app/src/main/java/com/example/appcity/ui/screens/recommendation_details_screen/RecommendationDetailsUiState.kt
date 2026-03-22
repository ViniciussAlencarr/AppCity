package com.example.appcity.ui.screens.recommendation_details_screen

import com.example.appcity.domain.model.Recommendation

sealed interface RecommendationDetailsUiState {
    object Loading : RecommendationDetailsUiState
    data class Success(val recommendation: Recommendation) : RecommendationDetailsUiState
    data class Error(val message: String) : RecommendationDetailsUiState
}