package com.example.weatherapp

import android.app.Application
import com.example.weatherapp.di.commonModule
import com.example.weatherapp.di.platformModule
import com.example.weatherapp.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class WeatherApp : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@WeatherApp)
            modules(
                commonModule(BuildConfig.WEATHER_API_KEY),
                platformModule(),
                viewModelModule
            )
        }
    }
}

