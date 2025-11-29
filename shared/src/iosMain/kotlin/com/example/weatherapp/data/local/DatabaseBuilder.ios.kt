package com.example.weatherapp.data.local

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import platform.Foundation.NSHomeDirectory

actual class DatabaseBuilder {
    actual fun build(): WeatherDatabase {
        val dbFile = NSHomeDirectory() + "/weather.db"
        return Room.databaseBuilder<WeatherDatabase>(
            name = dbFile,
        )
            .setDriver(BundledSQLiteDriver())
            .build()
    }
}

