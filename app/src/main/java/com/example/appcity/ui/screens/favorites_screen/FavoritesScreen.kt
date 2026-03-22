package com.example.appcity.ui.screens.favorites_screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.appcity.R
import com.example.appcity.data.repository.citiesMockData
import com.example.appcity.domain.model.Recommendation
import com.example.appcity.ui.components.RecommendationCard

@Composable
fun FavoritesScreen(
    windowSize: WindowWidthSizeClass,
    onRecommendationClicked: (Recommendation) -> Unit,
    modifier: Modifier = Modifier
) {
    val favorites = citiesMockData.flatMap { it.recommendations }.take(3) // Mock favorites

    if (favorites.isEmpty()) {
        Text(
            text = "Você ainda não tem favoritos.",
            style = MaterialTheme.typography.bodyLarge,
            modifier = modifier.padding(dimensionResource(R.dimen.md))
        )
    } else {
        val columns = when (windowSize) {
            WindowWidthSizeClass.Compact -> 1
            WindowWidthSizeClass.Medium -> 2
            else -> 3
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            contentPadding = PaddingValues(dimensionResource(R.dimen.md)),
            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.md)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.md)),
            modifier = modifier.fillMaxSize()
        ) {
            items(favorites, key = { it.id }) { recommendation ->
                RecommendationCard(
                    recommendation = recommendation,
                    onClick = { onRecommendationClicked(recommendation) }
                )
            }
        }
    }
}
