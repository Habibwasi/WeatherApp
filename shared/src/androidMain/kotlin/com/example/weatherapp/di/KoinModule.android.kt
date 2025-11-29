package com.example.weatherapp.di

import com.example.weatherapp.data.local.DatabaseBuilder
import com.example.weatherapp.data.local.WeatherDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual fun platformModule() = module {
    single<WeatherDatabase> { DatabaseBuilder(androidContext()).build() }
}

