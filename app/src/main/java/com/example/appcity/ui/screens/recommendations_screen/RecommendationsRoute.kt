package com.example.appcity.ui.screens.recommendations_screen

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.appcity.domain.model.Recommendation

@Composable
fun RecommendationsRoute(
    viewModel: RecommendationViewModel = hiltViewModel(),
    onRecommendationClicked: (Recommendation) -> Unit,
    windowSize: WindowWidthSizeClass
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    RecommendationsScreen(
        state = state,
        onRetry = viewModel::fetchRecommendationsByCity,
        onItemClick = onRecommendationClicked,
        modifier = Modifier.fillMaxWidth(),
    )
}
