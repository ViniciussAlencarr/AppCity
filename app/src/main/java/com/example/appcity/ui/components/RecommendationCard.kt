package com.example.appcity.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import coil.compose.AsyncImage
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.appcity.R
import coil.request.ImageRequest
import com.example.appcity.data.repository.citiesMockData
import com.example.appcity.domain.model.Recommendation

@Composable
fun RecommendationCard(
    recommendation: Recommendation,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = dimensionResource(R.dimen.md),
                vertical = dimensionResource(R.dimen.sm)
            )
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = dimensionResource(R.dimen.sm)),
        shape = MaterialTheme.shapes.medium
    ) {
        Column {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(recommendation.imageUrl)
                    .crossfade(true) // Optional: add a crossfade effect
                    .build(),
                contentDescription = recommendation.description, // For accessibility
                contentScale = ContentScale.Crop, // Optional: adjust how the image is scaled
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp) // Optional: set a specific size
            )
        }

        Column(
            modifier = Modifier
                .padding(dimensionResource(R.dimen.md))
                .fillMaxWidth()
        ) {
            Text(
                text = recommendation.placeName,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = recommendation.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = dimensionResource(R.dimen.sm))
            )
        }
    }
}

@Preview
@Composable
fun RecommendationCardPreview() {
    RecommendationCard(
        recommendation = citiesMockData[0].recommendations[0],
        onClick = {}
    )
}