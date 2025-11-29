package com.example.weatherapp.domain.usecase

import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.domain.repository.WeatherRepository
import kotlinx.coroutines.flow.Flow

class GetLocalWeatherUseCase(
    private val repository: WeatherRepository
) {
    operator fun invoke(): Flow<List<Weather>> {
        return repository.getAllLocalWeather()
    }
}

