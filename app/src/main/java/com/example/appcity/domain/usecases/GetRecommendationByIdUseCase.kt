package com.example.appcity.domain.usecases

import com.example.appcity.data.repository.RecommendationsRepository
import com.example.appcity.domain.model.Recommendation
import javax.inject.Inject

class RecommendationNotFoundException : Exception()

class GetRecommendationByIdUseCase @Inject constructor(
    private val repository: RecommendationsRepository
) {
    suspend operator fun invoke(id: String): Recommendation {
        return repository.getRecommendationById(id) ?: throw RecommendationNotFoundException()
    }
}