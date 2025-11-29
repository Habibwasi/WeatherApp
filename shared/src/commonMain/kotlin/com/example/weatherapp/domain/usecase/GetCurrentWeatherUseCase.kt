package com.example.weatherapp.domain.usecase

import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.domain.repository.WeatherRepository

class GetCurrentWeatherUseCase(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(cityName: String, forceRefresh: Boolean = false): Result<Weather> {
        return repository.getCurrentWeather(cityName, forceRefresh)
    }
}

