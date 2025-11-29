package com.example.weatherapp.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ForecastResponse(
    @SerialName("cod")
    val code: String,
    @SerialName("message")
    val message: Int,
    @SerialName("cnt")
    val count: Int,
    @SerialName("list")
    val list: List<ForecastItem>,
    @SerialName("city")
    val city: City
)

@Serializable
data class ForecastItem(
    @SerialName("dt")
    val timestamp: Long,
    @SerialName("main")
    val main: MainWeatherData,
    @SerialName("weather")
    val weather: List<WeatherInfo>,
    @SerialName("clouds")
    val clouds: Clouds,
    @SerialName("wind")
    val wind: Wind,
    @SerialName("visibility")
    val visibility: Int,
    @SerialName("pop")
    val probabilityOfPrecipitation: Double,
    @SerialName("sys")
    val sys: ForecastSys,
    @SerialName("dt_txt")
    val dateTimeText: String
)

@Serializable
data class ForecastSys(
    @SerialName("pod")
    val partOfDay: String
)

@Serializable
data class City(
    @SerialName("id")
    val id: Long,
    @SerialName("name")
    val name: String,
    @SerialName("coord")
    val coordinates: Coordinates,
    @SerialName("country")
    val country: String,
    @SerialName("population")
    val population: Long,
    @SerialName("timezone")
    val timezone: Int,
    @SerialName("sunrise")
    val sunrise: Long,
    @SerialName("sunset")
    val sunset: Long
)

