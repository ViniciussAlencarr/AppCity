package com.example.appcity.domain.model

data class Recommendation(
    val id: String, // Útil para a tela de Detalhes
    val placeName: String,
    val description: String, // Adicionei descrição para a tela de Detalhes
    val imageUrl: String? = null, // URL da imagem para a tela de Detalhes
    val hoursOfOperation: List<Pair<String, String>>
)