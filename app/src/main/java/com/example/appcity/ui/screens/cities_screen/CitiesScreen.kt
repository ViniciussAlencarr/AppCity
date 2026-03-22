package com.example.appcity.ui.screens.cities_screen

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.appcity.R
import com.example.appcity.domain.model.City
import com.example.appcity.domain.model.Recommendation
import com.example.appcity.ui.components.CityCard
import com.example.appcity.ui.components.RecommendationsCardList
import com.example.appcity.ui.utils.CitiesContentType

@Composable
fun CitiesScreen(
    contentType: CitiesContentType,
    modifier: Modifier = Modifier,
    onCityClicked: (City) -> Unit,
    onRecommendationClicked: (Recommendation) -> Unit,
    viewModel: CitiesViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    when (val currentState = state) {
        is CitiesUiState.Loading -> {
            Text("Carregando...")
        }

        is CitiesUiState.Error -> {
            val errMsg = currentState.message
            Text("Erro: $errMsg")
        }

        is CitiesUiState.Success -> {
            if (contentType == CitiesContentType.LIST_AND_RECOMMENDATIONS) {
                BackHandler(enabled = currentState.selectedCity != null) {
                    viewModel.resetCitySelection()
                }

                Row(modifier = modifier) {
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(top = dimensionResource(R.dimen.sm))
                    ) {
                        items(currentState.cities) { city ->
                            CityCard(
                                city = city,
                                modifier = Modifier.padding(
                                    bottom = dimensionResource(R.dimen.md),
                                    start = dimensionResource(R.dimen.md)
                                ),
                                onClick = {
                                    viewModel.onCitySelected(city)
                                }
                            )
                        }
                    }

                    Box(modifier = Modifier.weight(1.5f)) {
                        currentState.selectedCity?.let { city ->
                            RecommendationsCardList(
                                recommendations = city.recommendations,
                                onCardItemClick = onRecommendationClicked
                            )
                        } ?: Text(
                            "Selecione uma cidade para ver as recomendações",
                            modifier = Modifier.padding(dimensionResource(R.dimen.md))
                        )
                    }
                }
            } else {
                LazyColumn(modifier) {
                    items(currentState.cities) { city ->
                        CityCard(
                            city = city,
                            modifier = Modifier.padding(
                                horizontal = dimensionResource(R.dimen.md),
                                vertical = dimensionResource(R.dimen.sm)
                            ), onClick = {
                                onCityClicked(city)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CitiesScreenPreview() {
    CitiesScreen(
        contentType = CitiesContentType.LIST_ONLY,
        onCityClicked = {},
        onRecommendationClicked = {}
    )
}
