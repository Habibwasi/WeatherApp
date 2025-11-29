package com.example.weatherapp.data.mapper

import com.example.weatherapp.data.local.entity.ForecastEntity
import com.example.weatherapp.data.local.entity.WeatherEntity
import com.example.weatherapp.data.model.ForecastItem
import com.example.weatherapp.data.model.ForecastResponse
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.domain.model.Forecast
import com.example.weatherapp.domain.model.Weather
import kotlinx.datetime.Clock

fun WeatherResponse.toWeather(): Weather {
    return Weather(
        cityId = cityId,
        cityName = cityName,
        country = sys.country,
        temperature = main.temperature,
        feelsLike = main.feelsLike,
        tempMin = main.tempMin,
        tempMax = main.tempMax,
        pressure = main.pressure,
        humidity = main.humidity,
        weatherMain = weather.firstOrNull()?.main ?: "",
        weatherDescription = weather.firstOrNull()?.description ?: "",
        weatherIcon = weather.firstOrNull()?.icon ?: "",
        windSpeed = wind.speed,
        cloudiness = clouds.cloudiness,
        sunrise = sys.sunrise,
        sunset = sys.sunset,
        timestamp = timestamp,
        latitude = coordinates.latitude,
        longitude = coordinates.longitude
    )
}

fun WeatherResponse.toWeatherEntity(): WeatherEntity {
    return WeatherEntity(
        cityId = cityId,
        cityName = cityName,
        country = sys.country,
        temperature = main.temperature,
        feelsLike = main.feelsLike,
        tempMin = main.tempMin,
        tempMax = main.tempMax,
        pressure = main.pressure,
        humidity = main.humidity,
        weatherMain = weather.firstOrNull()?.main ?: "",
        weatherDescription = weather.firstOrNull()?.description ?: "",
        weatherIcon = weather.firstOrNull()?.icon ?: "",
        windSpeed = wind.speed,
        cloudiness = clouds.cloudiness,
        sunrise = sys.sunrise,
        sunset = sys.sunset,
        timestamp = timestamp,
        latitude = coordinates.latitude,
        longitude = coordinates.longitude,
        lastUpdated = Clock.System.now().toEpochMilliseconds()
    )
}

fun WeatherEntity.toWeather(): Weather {
    return Weather(
        cityId = cityId,
        cityName = cityName,
        country = country,
        temperature = temperature,
        feelsLike = feelsLike,
        tempMin = tempMin,
        tempMax = tempMax,
        pressure = pressure,
        humidity = humidity,
        weatherMain = weatherMain,
        weatherDescription = weatherDescription,
        weatherIcon = weatherIcon,
        windSpeed = windSpeed,
        cloudiness = cloudiness,
        sunrise = sunrise,
        sunset = sunset,
        timestamp = timestamp,
        latitude = latitude,
        longitude = longitude
    )
}

fun ForecastItem.toForecastEntity(cityId: Long, cityName: String, country: String): ForecastEntity {
    return ForecastEntity(
        cityId = cityId,
        cityName = cityName,
        country = country,
        timestamp = timestamp,
        temperature = main.temperature,
        feelsLike = main.feelsLike,
        tempMin = main.tempMin,
        tempMax = main.tempMax,
        pressure = main.pressure,
        humidity = main.humidity,
        weatherMain = weather.firstOrNull()?.main ?: "",
        weatherDescription = weather.firstOrNull()?.description ?: "",
        weatherIcon = weather.firstOrNull()?.icon ?: "",
        windSpeed = wind.speed,
        cloudiness = clouds.cloudiness,
        probabilityOfPrecipitation = probabilityOfPrecipitation,
        dateTimeText = dateTimeText,
        lastUpdated = Clock.System.now().toEpochMilliseconds()
    )
}

fun ForecastEntity.toForecast(): Forecast {
    return Forecast(
        cityId = cityId,
        cityName = cityName,
        country = country,
        timestamp = timestamp,
        temperature = temperature,
        feelsLike = feelsLike,
        tempMin = tempMin,
        tempMax = tempMax,
        pressure = pressure,
        humidity = humidity,
        weatherMain = weatherMain,
        weatherDescription = weatherDescription,
        weatherIcon = weatherIcon,
        windSpeed = windSpeed,
        cloudiness = cloudiness,
        probabilityOfPrecipitation = probabilityOfPrecipitation,
        dateTimeText = dateTimeText
    )
}

fun ForecastResponse.toForecastEntities(): List<ForecastEntity> {
    return list.map { it.toForecastEntity(city.id, city.name, city.country) }
}

