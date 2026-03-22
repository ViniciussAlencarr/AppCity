package com.example.appcity.ui.screens.recommendation_details_screen

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.appcity.data.repository.citiesMockData
import com.example.appcity.domain.model.Recommendation

data class Review(
    val userName: String,
    val rating: Int,
    val comment: String,
    val date: String
)

@Composable
fun RecommendationDetailsScreen(
    modifier: Modifier = Modifier,
    recommendation: Recommendation,
    windowSize: WindowWidthSizeClass,
) {
    val isExpanded = windowSize == WindowWidthSizeClass.Expanded
    val scrollState = rememberScrollState()

    if (isExpanded) {
        // Layout para Telas Grandes (Tablet/Desktop)
        Row(
            modifier = modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            RecommendationHeader(
                recommendation = recommendation,
                modifier = Modifier
                    .weight(1.2f)
                    .fillMaxHeight()
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scrollState),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DetailsContent(
                    recommendation = recommendation
                )
            }
        }
    } else {
        // Layout para Telas Pequenas (Celular)
        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            RecommendationHeader(
                recommendation = recommendation,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            )

            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DetailsContent(
                    recommendation = recommendation
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun DetailsContent(
    modifier: Modifier = Modifier,
    recommendation: Recommendation
) {
    var openingHoursIsOpen by remember { mutableStateOf(false) }

    val suggestionsTagsMock = listOf("Cultura", "Histórico", "Museu", "Lazer", "Ar livre")

    // Categorias
    CategoryTags(tags = suggestionsTagsMock)

    // Título e Localização
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = recommendation.placeName,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Filled.LocationOn,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = "75001 Paris, França",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }

    // Seção Sobre
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = "Sobre",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = recommendation.description,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }

    OpeningHoursSection(
        isOpen = openingHoursIsOpen,
        openingHours = recommendation.hoursOfOperation,
        onToggle = { openingHoursIsOpen = !openingHoursIsOpen }
    )

    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

    ReviewsSection()
}

@Composable
private fun RecommendationHeader(
    recommendation: Recommendation,
    modifier: Modifier = Modifier
) {
    Card(
        shape = MaterialTheme.shapes.extraLarge,
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        AsyncImage(
            model = recommendation.imageUrl,
            contentDescription = recommendation.description, // For accessibility
            contentScale = ContentScale.Crop, // Optional: adjust how the image is scaled
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@Composable
private fun ReviewsSection() {
    val reviews = listOf(
        Review("Ana Silva", 5, "Lugar incrível! A arquitetura é de tirar o fôlego.", "Há 2 dias"),
        Review(
            "Carlos Souza",
            4,
            "Muito cheio no final de semana, mas vale a pena.",
            "Há 1 semana"
        ),
        Review("Julia Lima", 5, "Uma experiência cultural sem igual.", "Há 1 mês")
    )

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            text = "Avaliações",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold
        )

        reviews.forEach { review ->
            ReviewItem(review)
        }
    }
}

@Composable
private fun ReviewItem(review: Review) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Avatar fake
        Card(
            shape = CircleShape,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
            modifier = Modifier.size(40.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(review.userName.take(1), fontWeight = FontWeight.Bold)
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = review.userName,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = review.date,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.outline
                )
            }

            Row(modifier = Modifier.padding(vertical = 2.dp)) {
                repeat(review.rating) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFB400),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Text(
                text = review.comment,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// Reutilizando os componentes menores com pequenos ajustes estéticos
@Composable
private fun OpeningHoursSection(
    isOpen: Boolean,
    openingHours: List<Pair<String, String>>,
    onToggle: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(
                alpha = 0.5f
            )
        ),
        onClick = onToggle
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Horário de Funcionamento", fontWeight = FontWeight.Medium)
                val rotation by animateFloatAsState(if (isOpen) 180f else 0f)
                Icon(
                    imageVector = Icons.Filled.ArrowDropDown,
                    contentDescription = null,
                    modifier = Modifier.rotate(rotation)
                )
            }
            if (isOpen) {
                Spacer(modifier = Modifier.height(8.dp))
                openingHours.forEach { (day, hour) ->
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp)
                    ) {
                        Text(text = day, style = MaterialTheme.typography.bodyMedium)
                        Text(
                            text = hour,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryTags(tags: List<String>) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(tags) { tag ->
            SuggestionChip(
                onClick = {},
                label = { Text(tag) },
                colors = SuggestionChipDefaults.suggestionChipColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)
                ),
                border = null
            )
        }
    }
}

// Previews atualizados
@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
fun RecommendationDetailsScreenPreviewSmall() {
    MaterialTheme {
        RecommendationDetailsScreen(
            recommendation = citiesMockData[0].recommendations[0],
            windowSize = WindowWidthSizeClass.Compact
        )
    }
}

@Preview(showBackground = true, device = "spec:width=1280dp,height=800dp,orientation=landscape")
@Composable
fun RecommendationDetailsScreenPreviewLarge() {
    MaterialTheme {
        RecommendationDetailsScreen(
            recommendation = citiesMockData[0].recommendations[0],
            windowSize = WindowWidthSizeClass.Expanded
        )
    }
}

// Helper para Box que faltou no import manual se necessário
@Composable
fun Box(modifier: Modifier, contentAlignment: Alignment, content: @Composable () -> Unit) {
    androidx.compose.foundation.layout.Box(
        modifier = modifier,
        contentAlignment = contentAlignment
    ) {
        content()
    }
}
