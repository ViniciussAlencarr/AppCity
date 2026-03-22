package com.example.appcity.data.repository

import com.example.appcity.domain.model.City
import com.example.appcity.domain.model.Recommendation
import javax.inject.Inject

class RecommendationsRepositoryImpl @Inject constructor() : RecommendationsRepository {
    override suspend fun getRecommendationsByCity(cityId: String): List<Recommendation>? {
        return citiesMockData.find { it.id == cityId }?.recommendations
    }

    override suspend fun getRecommendationById(id: String): Recommendation? {
        return citiesMockData.flatMap { it.recommendations }.find { it.id == id }
    }
}