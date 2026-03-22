package com.example.appcity.domain.usecases

import com.example.appcity.data.repository.CitiesRepository
import com.example.appcity.domain.model.City
import javax.inject.Inject

class GetCitiesUseCase @Inject constructor(
    private val repository: CitiesRepository
) {
    suspend operator fun invoke(): List<City> {
        // pode ser adicionado filtros/regra de negocios aqui para visualização
        val cities = repository.getCities()
        return cities
    }
}