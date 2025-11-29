package com.example.weatherapp.domain.usecase

import com.example.weatherapp.domain.model.Forecast
import com.example.weatherapp.domain.repository.WeatherRepository

class GetForecastUseCase(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(cityName: String, forceRefresh: Boolean = false): Result<List<Forecast>> {
        return repository.getForecast(cityName, forceRefresh)
    }
}

