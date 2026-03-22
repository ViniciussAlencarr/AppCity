package com.example.appcity.domain.model

import androidx.annotation.DrawableRes

data class City(
    val id: String, // Útil para identificar unicamente a cidade
    val name: String,
    val image: Int,
    val continent: String,
    val description: String,
    val country: String,
    // A lista de recomendações é parte integrante da cidade
    val recommendations: List<Recommendation>
)

