package com.example.weatherapp.domain.model

data class Forecast(
    val cityId: Long,
    val cityName: String,
    val country: String,
    val timestamp: Long,
    val temperature: Double,
    val feelsLike: Double,
    val tempMin: Double,
    val tempMax: Double,
    val pressure: Int,
    val humidity: Int,
    val weatherMain: String,
    val weatherDescription: String,
    val weatherIcon: String,
    val windSpeed: Double,
    val cloudiness: Int,
    val probabilityOfPrecipitation: Double,
    val dateTimeText: String
)

