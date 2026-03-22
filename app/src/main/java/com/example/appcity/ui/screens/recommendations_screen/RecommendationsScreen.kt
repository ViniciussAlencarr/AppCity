package com.example.appcity.ui.screens.recommendations_screen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.appcity.domain.model.Recommendation
import com.example.appcity.ui.components.RecommendationCard
import com.example.appcity.ui.components.RecommendationsCardList

@Composable
fun RecommendationsScreen(
    state: RecommendationsUiState,
    onRetry: () -> Unit,
    onItemClick: (Recommendation) -> Unit,
    modifier: Modifier = Modifier
) {
    when (state) {
        is RecommendationsUiState.Loading -> {
            Text("Carregando...")
        }

        is RecommendationsUiState.Empty -> {
            Text("Nenhuma recomendação encontrada")
        }

        is RecommendationsUiState.Success -> {
            RecommendationsCardList(
                modifier = modifier,
                recommendations = state.recommendations,
                onCardItemClick = onItemClick
            )
        }

        is RecommendationsUiState.Error -> {
            Text(state.message)
        }
    }
}



//@Preview
//@Composable
//fun RecommendationsScreenPreview() {
//    RecommendationsScreen(
//        onRetry = {}
//    )
//}