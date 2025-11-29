package com.example.weatherapp.domain.repository

import com.example.weatherapp.domain.model.Forecast
import com.example.weatherapp.domain.model.Weather
import kotlinx.coroutines.flow.Flow

interface WeatherRepository {
    suspend fun getCurrentWeather(cityName: String, forceRefresh: Boolean = false): Result<Weather>
    suspend fun getCurrentWeatherByCoordinates(latitude: Double, longitude: Double, forceRefresh: Boolean = false): Result<Weather>
    suspend fun getForecast(cityName: String, forceRefresh: Boolean = false): Result<List<Forecast>>
    fun getLocalWeatherByCityId(cityId: Long): Flow<Weather?>
    fun getLocalWeatherByCityName(cityName: String): Flow<List<Weather>>
    fun getAllLocalWeather(): Flow<List<Weather>>
    suspend fun deleteWeatherByCityId(cityId: Long)
}

