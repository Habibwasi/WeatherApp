package com.example.weatherapp.data.local

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver

actual class DatabaseBuilder(private val context: Context) {
    actual fun build(): WeatherDatabase {
        val dbFile = context.getDatabasePath("weather.db")
        return Room.databaseBuilder<WeatherDatabase>(
            context = context,
            name = dbFile.absolutePath
        )
            .setDriver(BundledSQLiteDriver())
            .build()
    }
}

