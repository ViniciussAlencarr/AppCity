package com.example.appcity.domain.usecases

import com.example.appcity.data.repository.RecommendationsRepository
import com.example.appcity.domain.model.Recommendation
import javax.inject.Inject

class CityNotFoundException : Exception()

class GetRecommendationsByCityUseCase @Inject constructor(
    private val repository: RecommendationsRepository
) {
    suspend operator fun invoke(cityId: String): List<Recommendation> {
        val recommendations =
            repository.getRecommendationsByCity(cityId) ?: throw CityNotFoundException()

        return recommendations
    }
}