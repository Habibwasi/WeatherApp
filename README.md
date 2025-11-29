# Weather App - Kotlin Multiplatform

A modern weather application built with Kotlin Multiplatform (KMP) using Room for local storage, Koin for dependency injection, and Ktor for networking.

## Features

- 🌤️ Current weather information for any city
- 📅 5-day weather forecast
- 💾 Local caching with Room database
- 🔄 Offline support
- 🎨 Material 3 Design
- 📱 Android support (iOS ready)

## Tech Stack

### Shared Module (KMP)
- **Ktor** - HTTP client for API calls
- **Room** - Local database for caching
- **Koin** - Dependency injection
- **kotlinx.serialization** - JSON parsing
- **kotlinx.coroutines** - Asynchronous programming
- **kotlinx.datetime** - Date/time utilities

### Android App
- **Jetpack Compose** - Modern UI toolkit
- **Material 3** - Design system
- **ViewModel** - State management
- **Koin Compose** - DI for Compose

## Architecture

The app follows Clean Architecture principles with three main layers:

```
📁 shared/
├── 📁 data/
│   ├── 📁 local/ (Room database, DAOs, entities)
│   ├── 📁 remote/ (Ktor API service)
│   ├── 📁 repository/ (Repository implementation)
│   └── 📁 mapper/ (Data mappers)
├── 📁 domain/
│   ├── 📁 model/ (Domain models)
│   ├── 📁 repository/ (Repository interface)
│   └── 📁 usecase/ (Business logic)
└── 📁 di/ (Dependency injection modules)

📁 app/
├── 📁 presentation/ (ViewModels, UI screens)
└── 📁 ui/theme/ (Compose theme)
```

## Setup Instructions

### 1. Get OpenWeatherMap API Key

1. Sign up at [OpenWeatherMap](https://openweathermap.org/api)
2. Generate a free API key
3. Copy your API key

### 2. Configure API Key

Open `app/build.gradle.kts` and replace `YOUR_API_KEY_HERE` with your actual API key:

```kotlin
buildConfigField("String", "WEATHER_API_KEY", "\"your_actual_api_key_here\"")
```

### 3. Build and Run

1. Open the project in Android Studio
2. Sync Gradle files
3. Run the app on an emulator or physical device

## Usage

1. **Search for a city**: Enter a city name in the search bar and tap the search icon
2. **View current weather**: See temperature, humidity, wind speed, and more
3. **Check forecast**: Scroll horizontally through the 5-day forecast
4. **Recent searches**: Previously searched cities are saved locally

## API Reference

This app uses the [OpenWeatherMap API](https://openweathermap.org/api):
- **Current Weather**: `/data/2.5/weather`
- **5-Day Forecast**: `/data/2.5/forecast`

## Database Schema

### WeatherEntity
- City information (ID, name, country)
- Current conditions (temperature, humidity, pressure)
- Wind data
- Timestamps (sunrise, sunset, last updated)

### ForecastEntity
- Forecast data for 5 days (3-hour intervals)
- Weather conditions
- Probability of precipitation

## Dependencies

See `gradle/libs.versions.toml` for version information:
- Kotlin: 2.0.21
- Ktor: 3.0.1
- Room: 2.7.0-alpha11
- Koin: 4.0.0
- Compose BOM: 2024.11.00

## Future Enhancements

- [ ] iOS app support
- [ ] Location-based weather
- [ ] Weather maps
- [ ] Push notifications for severe weather
- [ ] Widget support
- [ ] Multiple cities management
- [ ] Dark/Light theme toggle
- [ ] Unit preferences (Celsius/Fahrenheit)

## License

This project is for educational purposes.

## Credits

- Weather data provided by [OpenWeatherMap](https://openweathermap.org/)
- Built with Kotlin Multiplatform

