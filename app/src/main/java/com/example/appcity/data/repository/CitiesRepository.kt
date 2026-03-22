package com.example.appcity.data.repository

import com.example.appcity.domain.model.City

interface CitiesRepository {
    suspend fun getCities(): List<City>
}