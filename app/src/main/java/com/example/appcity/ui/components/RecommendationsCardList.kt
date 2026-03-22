package com.example.appcity.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import com.example.appcity.R
import com.example.appcity.domain.model.Recommendation

@Composable
fun RecommendationsCardList(
    modifier: Modifier = Modifier,
    onCardItemClick: (Recommendation) -> Unit,
    recommendations: List<Recommendation>
) {
    LazyColumn(modifier) {
        items(recommendations) { recommendation ->
            RecommendationCard(
                recommendation = recommendation,
                onClick = {
                    onCardItemClick(recommendation)
                }
            )
        }
    }
}