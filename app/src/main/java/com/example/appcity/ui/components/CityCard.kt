package com.example.appcity.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.appcity.R
import com.example.appcity.data.repository.citiesMockData
import com.example.appcity.domain.model.City

@Composable
fun CityCard(
    city: City,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .height(520.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(dimensionResource(R.dimen.sm))
    ) {
        Column() {
            Box {
                Image(
                    painter = painterResource(city.image),
                    contentDescription = city.name,
                    modifier = Modifier.matchParentSize(),
                    contentScale = ContentScale.Crop
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.7f)
                                )
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(dimensionResource(R.dimen.md))
                ) {
                    Text(
                        text = city.continent.uppercase(),
                        color = Color.White,
                        fontWeight = FontWeight.Normal,
                        style = MaterialTheme.typography.labelMedium
                    )

                    Text(
                        text = city.name,
                        color = Color.White,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = city.description,
                        color = Color.White.copy(.85f),
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 2
                    )

                    Text(
                        text = city.country,
                        color = Color.Cyan,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(
                            top = dimensionResource(R.dimen.md)
                        )
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CityCardPreview() {
    CityCard(
        city = citiesMockData[1],
        onClick = {}
    )
}