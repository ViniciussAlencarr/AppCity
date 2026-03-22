package com.example.appcity.data.repository

import com.example.appcity.domain.model.Recommendation

interface RecommendationsRepository {
    suspend fun getRecommendationsByCity(cityId: String): List<Recommendation>?
    suspend fun getRecommendationById(id: String): Recommendation?
}