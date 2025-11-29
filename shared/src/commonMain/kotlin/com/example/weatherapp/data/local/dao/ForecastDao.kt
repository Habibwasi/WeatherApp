package com.example.weatherapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.weatherapp.data.local.entity.ForecastEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ForecastDao {
    @Query("SELECT * FROM forecast WHERE cityId = :cityId ORDER BY timestamp ASC")
    fun getForecastByCityId(cityId: Long): Flow<List<ForecastEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertForecasts(forecasts: List<ForecastEntity>)

    @Query("DELETE FROM forecast WHERE cityId = :cityId")
    suspend fun deleteForecastByCityId(cityId: Long)

    @Query("DELETE FROM forecast")
    suspend fun deleteAllForecasts()

    @Query("DELETE FROM forecast WHERE timestamp < :timestamp")
    suspend fun deleteOldForecasts(timestamp: Long)
}

