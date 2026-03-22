package com.example.appcity.di

import com.example.appcity.data.repository.CitiesRepository
import com.example.appcity.data.repository.CitiesRepositoryImpl
import com.example.appcity.data.repository.RecommendationsRepository
import com.example.appcity.data.repository.RecommendationsRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindCitiesRepository(
        citiesRepositoryImpl: CitiesRepositoryImpl
    ): CitiesRepository


    @Binds
    @Singleton
    abstract fun bindRecommendationsRepository(
        recommendationsRepositoryImpl: RecommendationsRepositoryImpl
    ): RecommendationsRepository
}
