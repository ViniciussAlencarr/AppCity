package com.example.appcity.ui.screens.recommendation_details_screen

import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun RecommendationDetailsRoute(
    modifier: Modifier = Modifier,
    windowSize: WindowWidthSizeClass,
    viewModel: RecommendationDetailsViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    when (state) {
        is RecommendationDetailsUiState.Loading -> {
            Text("Carregando...")
        }

        is RecommendationDetailsUiState.Success -> {
            RecommendationDetailsScreen(
                windowSize = windowSize,
                recommendation = (state as RecommendationDetailsUiState.Success).recommendation,

            )
        }

        is RecommendationDetailsUiState.Error -> {
            Text((state as RecommendationDetailsUiState.Error).message)
        }
    }
}