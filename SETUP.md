# Setup Instructions for Weather App

## Step-by-Step Setup Guide

### 1. Sync Gradle Files
After all files are created, you need to sync the Gradle files:
- Click on **File** → **Sync Project with Gradle Files**
- Or click the **Sync Now** button that appears at the top of the editor
- Wait for the sync to complete (this may take a few minutes)

### 2. Add Your OpenWeatherMap API Key

1. Sign up for a free account at [OpenWeatherMap](https://openweathermap.org/api)
2. Navigate to API Keys section and copy your key
3. Open `app/build.gradle.kts`
4. Find this line (around line 19):
   ```kotlin
   buildConfigField("String", "WEATHER_API_KEY", "\"YOUR_API_KEY_HERE\"")
   ```
5. Replace `YOUR_API_KEY_HERE` with your actual API key:
   ```kotlin
   buildConfigField("String", "WEATHER_API_KEY", "\"abc123def456your-actual-key\"")
   ```

### 3. Build the Project

After Gradle sync completes:
- Click **Build** → **Rebuild Project**
- Wait for the build to finish

### 4. Run the App

1. Connect an Android device or start an emulator
2. Click the green **Run** button (▶️) or press `Shift+F10`
3. Select your device/emulator
4. Wait for the app to install and launch

## Troubleshooting

### Gradle Sync Errors

If you encounter Gradle sync errors:
1. Make sure you have the latest Android Studio (Hedgehog or later recommended)
2. Check that your Android SDK is up to date
3. Try **File** → **Invalidate Caches** → **Invalidate and Restart**

### Build Errors

If the build fails:
1. Check that you've added the API key correctly
2. Ensure all dependencies are downloaded (check Gradle console)
3. Clean and rebuild: **Build** → **Clean Project**, then **Build** → **Rebuild Project**

### Room Database Errors

If you see Room-related errors:
- The Room KMP version (2.7.0-alpha11) requires Android Studio Hedgehog or later
- Make sure KSP plugin is properly applied

### API Key Issues

If the app builds but doesn't fetch weather data:
1. Verify your OpenWeatherMap API key is active (can take 10-15 minutes after creation)
2. Check that you have internet permission in AndroidManifest.xml
3. Test your API key directly: `https://api.openweathermap.org/data/2.5/weather?q=London&appid=YOUR_API_KEY`

## Testing the App

1. Launch the app
2. Type a city name (e.g., "London", "New York", "Tokyo")
3. Tap the search icon
4. View the current weather and 5-day forecast
5. Search for more cities - they'll be saved locally

## Project Structure Overview

```
WeatherApp/
├── shared/                          # KMP shared module
│   └── src/
│       ├── commonMain/             # Platform-independent code
│       │   └── kotlin/
│       │       └── com/example/weatherapp/
│       │           ├── data/       # Data layer
│       │           ├── domain/     # Business logic
│       │           └── di/         # Dependency injection
│       ├── androidMain/            # Android-specific code
│       └── iosMain/                # iOS-specific code (future)
│
└── app/                            # Android application
    └── src/main/
        ├── java/com/example/weatherapp/
        │   ├── presentation/       # ViewModels & UI
        │   ├── ui/theme/          # Compose theme
        │   ├── MainActivity.kt
        │   └── WeatherApp.kt      # Application class
        └── AndroidManifest.xml

```

## Key Files

- `shared/build.gradle.kts` - KMP module configuration
- `app/build.gradle.kts` - Android app configuration
- `gradle/libs.versions.toml` - Centralized dependency versions
- `shared/src/commonMain/.../di/KoinModule.kt` - Dependency injection setup
- `app/src/main/.../presentation/WeatherScreen.kt` - Main UI

## Next Steps

After the app is running:
1. Customize the UI theme in `ui/theme/`
2. Add more features (location-based weather, widgets, etc.)
3. Implement iOS support
4. Add unit tests

## Resources

- [OpenWeatherMap API Docs](https://openweathermap.org/api)
- [Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Ktor Client](https://ktor.io/docs/client.html)
- [Room Database](https://developer.android.com/training/data-storage/room)
- [Koin DI](https://insert-koin.io/)

## Support

If you encounter issues:
1. Check the Gradle console for detailed error messages
2. Verify all dependencies are correctly specified
3. Ensure your Android Studio is updated
4. Check that the OpenWeatherMap API is accessible

Happy coding! 🌤️

