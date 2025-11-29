package com.example.weatherapp.di

import com.example.weatherapp.data.local.DatabaseBuilder
import com.example.weatherapp.data.local.WeatherDatabase
import com.example.weatherapp.data.remote.WeatherApiService
import com.example.weatherapp.data.repository.WeatherRepositoryImpl
import com.example.weatherapp.domain.repository.WeatherRepository
import com.example.weatherapp.domain.usecase.GetCurrentWeatherUseCase
import com.example.weatherapp.domain.usecase.GetForecastUseCase
import com.example.weatherapp.domain.usecase.GetLocalWeatherUseCase
import io.ktor.client.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import org.koin.core.module.Module
import org.koin.dsl.module

fun commonModule(apiKey: String) = module {
    // Ktor Client
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                    prettyPrint = true
                })
            }
            install(Logging) {
                logger = Logger.DEFAULT
                level = LogLevel.INFO
            }
        }
    }

    // API Service
    single { WeatherApiService(get(), apiKey) }

    // Repository
    single<WeatherRepository> { WeatherRepositoryImpl(get(), get()) }

    // Use Cases
    single { GetCurrentWeatherUseCase(get()) }
    single { GetForecastUseCase(get()) }
    single { GetLocalWeatherUseCase(get()) }
}

expect fun platformModule(): Module

