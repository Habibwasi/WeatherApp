package com.example.weatherapp.data.repository

import com.example.weatherapp.data.local.WeatherDatabase
import com.example.weatherapp.data.mapper.toForecast
import com.example.weatherapp.data.mapper.toForecastEntities
import com.example.weatherapp.data.mapper.toWeather
import com.example.weatherapp.data.mapper.toWeatherEntity
import com.example.weatherapp.data.remote.WeatherApiService
import com.example.weatherapp.domain.model.Forecast
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.domain.repository.WeatherRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.Clock

class WeatherRepositoryImpl(
    private val apiService: WeatherApiService,
    private val database: WeatherDatabase
) : WeatherRepository {

    companion object {
        private const val CACHE_DURATION = 10 * 60 * 1000L // 10 minutes in milliseconds
    }

    override suspend fun getCurrentWeather(
        cityName: String,
        forceRefresh: Boolean
    ): Result<Weather> {
        return try {
            val response = apiService.getCurrentWeather(cityName)
            val weatherEntity = response.toWeatherEntity()
            database.weatherDao().insertWeather(weatherEntity)
            Result.success(response.toWeather())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getCurrentWeatherByCoordinates(
        latitude: Double,
        longitude: Double,
        forceRefresh: Boolean
    ): Result<Weather> {
        return try {
            val response = apiService.getCurrentWeatherByCoordinates(latitude, longitude)
            val weatherEntity = response.toWeatherEntity()
            database.weatherDao().insertWeather(weatherEntity)
            Result.success(response.toWeather())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getForecast(
        cityName: String,
        forceRefresh: Boolean
    ): Result<List<Forecast>> {
        return try {
            val response = apiService.getForecast(cityName)
            val forecastEntities = response.toForecastEntities()

            // Delete old forecasts for this city
            if (forecastEntities.isNotEmpty()) {
                database.forecastDao().deleteForecastByCityId(forecastEntities.first().cityId)
                database.forecastDao().insertForecasts(forecastEntities)
            }

            Result.success(forecastEntities.map { it.toForecast() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getLocalWeatherByCityId(cityId: Long): Flow<Weather?> {
        return database.weatherDao().getWeatherByCityId(cityId).map { it?.toWeather() }
    }

    override fun getLocalWeatherByCityName(cityName: String): Flow<List<Weather>> {
        return database.weatherDao().getWeatherByCityName(cityName).map { list ->
            list.map { it.toWeather() }
        }
    }

    override fun getAllLocalWeather(): Flow<List<Weather>> {
        return database.weatherDao().getAllWeather().map { list ->
            list.map { it.toWeather() }
        }
    }

    override suspend fun deleteWeatherByCityId(cityId: Long) {
        database.weatherDao().deleteWeatherByCityId(cityId)
        database.forecastDao().deleteForecastByCityId(cityId)
    }

    private fun isCacheValid(lastUpdated: Long): Boolean {
        val currentTime = Clock.System.now().toEpochMilliseconds()
        return (currentTime - lastUpdated) < CACHE_DURATION
    }
}

