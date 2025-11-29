package com.example.weatherapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.domain.model.Forecast
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.domain.usecase.GetCurrentWeatherUseCase
import com.example.weatherapp.domain.usecase.GetForecastUseCase
import com.example.weatherapp.domain.usecase.GetLocalWeatherUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class WeatherUiState(
    val isLoading: Boolean = false,
    val currentWeather: Weather? = null,
    val forecast: List<Forecast> = emptyList(),
    val savedWeather: List<Weather> = emptyList(),
    val error: String? = null
)

class WeatherViewModel(
    private val getCurrentWeatherUseCase: GetCurrentWeatherUseCase,
    private val getForecastUseCase: GetForecastUseCase,
    private val getLocalWeatherUseCase: GetLocalWeatherUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    init {
        observeLocalWeather()
    }

    private fun observeLocalWeather() {
        viewModelScope.launch {
            getLocalWeatherUseCase().collect { savedWeather ->
                _uiState.update { it.copy(savedWeather = savedWeather) }
            }
        }
    }

    fun searchWeather(cityName: String) {
        if (cityName.isBlank()) {
            _uiState.update { it.copy(error = "Please enter a city name") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            getCurrentWeatherUseCase(cityName).fold(
                onSuccess = { weather ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            currentWeather = weather,
                            error = null
                        )
                    }
                    loadForecast(cityName)
                },
                onFailure = { exception ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = exception.message ?: "Failed to load weather data"
                        )
                    }
                }
            )
        }
    }

    private fun loadForecast(cityName: String) {
        viewModelScope.launch {
            getForecastUseCase(cityName).fold(
                onSuccess = { forecast ->
                    _uiState.update { it.copy(forecast = forecast) }
                },
                onFailure = { exception ->
                    // Forecast is optional, don't show error
                    println("Forecast error: ${exception.message}")
                }
            )
        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}

