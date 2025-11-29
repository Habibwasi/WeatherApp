package com.example.weatherapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.weatherapp.data.local.entity.WeatherEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherDao {
    @Query("SELECT * FROM weather WHERE cityId = :cityId")
    fun getWeatherByCityId(cityId: Long): Flow<WeatherEntity?>

    @Query("SELECT * FROM weather WHERE cityName LIKE '%' || :cityName || '%'")
    fun getWeatherByCityName(cityName: String): Flow<List<WeatherEntity>>

    @Query("SELECT * FROM weather ORDER BY lastUpdated DESC")
    fun getAllWeather(): Flow<List<WeatherEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWeather(weather: WeatherEntity)

    @Query("DELETE FROM weather WHERE cityId = :cityId")
    suspend fun deleteWeatherByCityId(cityId: Long)

    @Query("DELETE FROM weather")
    suspend fun deleteAllWeather()

    @Query("SELECT * FROM weather ORDER BY lastUpdated DESC LIMIT 1")
    fun getLastUpdatedWeather(): Flow<WeatherEntity?>
}

