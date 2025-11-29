package com.example.weatherapp.data.remote

import com.example.weatherapp.data.model.ForecastResponse
import com.example.weatherapp.data.model.WeatherResponse
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*

class WeatherApiService(
    private val client: HttpClient,
    private val apiKey: String
) {
    companion object {
        private const val BASE_URL = "https://api.openweathermap.org/data/2.5"
    }

    suspend fun getCurrentWeather(
        cityName: String,
        units: String = "metric"
    ): WeatherResponse {
        return client.get("$BASE_URL/weather") {
            parameter("q", cityName)
            parameter("appid", apiKey)
            parameter("units", units)
        }.body()
    }

    suspend fun getCurrentWeatherByCoordinates(
        latitude: Double,
        longitude: Double,
        units: String = "metric"
    ): WeatherResponse {
        return client.get("$BASE_URL/weather") {
            parameter("lat", latitude)
            parameter("lon", longitude)
            parameter("appid", apiKey)
            parameter("units", units)
        }.body()
    }

    suspend fun getForecast(
        cityName: String,
        units: String = "metric"
    ): ForecastResponse {
        return client.get("$BASE_URL/forecast") {
            parameter("q", cityName)
            parameter("appid", apiKey)
            parameter("units", units)
        }.body()
    }

    suspend fun getForecastByCoordinates(
        latitude: Double,
        longitude: Double,
        units: String = "metric"
    ): ForecastResponse {
        return client.get("$BASE_URL/forecast") {
            parameter("lat", latitude)
            parameter("lon", longitude)
            parameter("appid", apiKey)
            parameter("units", units)
        }.body()
    }
}

