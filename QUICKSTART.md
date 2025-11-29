# Quick Start Guide ⚡

Get your Weather App running in 5 minutes!

## Prerequisites Checklist
- [ ] Android Studio installed (Hedgehog 2023.1.1 or later)
- [ ] Internet connection
- [ ] Android emulator or physical device

## Steps

### 1️⃣ Sync Gradle (2 minutes)
```
Click: File → Sync Project with Gradle Files
Wait for sync to complete...
```

### 2️⃣ Get API Key (2 minutes)
1. Visit: https://openweathermap.org/api
2. Click "Sign Up" (or Sign In)
3. Get your API key from the dashboard
4. **Wait 10-15 minutes** for key activation ⏰

### 3️⃣ Add API Key (30 seconds)
Open `app/build.gradle.kts`, find line 19:
```kotlin
buildConfigField("String", "WEATHER_API_KEY", "\"YOUR_API_KEY_HERE\"")
```

Replace with your key:
```kotlin
buildConfigField("String", "WEATHER_API_KEY", "\"abc123yourkey456\"")
```

### 4️⃣ Build & Run (1 minute)
```
Click: Build → Rebuild Project
Then: Run ▶️ (or Shift+F10)
```

## Test It!
1. Type "London" in search box
2. Tap search icon 🔍
3. See weather! ☀️

## Troubleshooting

### Gradle sync fails?
- Update Android Studio
- File → Invalidate Caches → Restart

### Build errors?
- Check API key is added correctly
- Clean: Build → Clean Project
- Rebuild: Build → Rebuild Project

### No weather data?
- Wait 15 min after creating API key
- Check internet connection
- Test key: https://api.openweathermap.org/data/2.5/weather?q=London&appid=YOUR_KEY

### App crashes?
- Check Logcat for errors
- Verify AndroidManifest has INTERNET permission
- Ensure BuildConfig is generated (rebuild)

## What You Should See

### On Launch
- Empty search bar
- "Enter city name" placeholder
- Recently searched cities (if any)

### After Search
- City name and country
- Large temperature display
- Weather description
- Feels like temperature
- Min/Max temps, humidity, pressure
- Wind speed, cloudiness
- Sunrise/Sunset times
- Horizontal scrolling 5-day forecast

## Sample Cities to Try
- London
- New York
- Tokyo
- Paris
- Sydney
- Dubai
- Mumbai
- São Paulo

## Files You Can Customize

### Colors & Theme
`app/src/main/java/com/example/weatherapp/ui/theme/Color.kt`

### UI Layout
`app/src/main/java/com/example/weatherapp/presentation/WeatherScreen.kt`

### API Configuration
`shared/src/commonMain/kotlin/com/example/weatherapp/data/remote/WeatherApiService.kt`

## Need Help?

1. Check `SETUP.md` for detailed instructions
2. Check `API_SETUP.md` for API key help
3. Check `IMPLEMENTATION_SUMMARY.md` for what's included
4. Review Logcat for error messages

## Success! 🎉

If you see weather data, congratulations! You now have a working KMP Weather App with:
- ✅ Ktor for networking
- ✅ Room for local database
- ✅ Koin for dependency injection
- ✅ Jetpack Compose UI
- ✅ Material 3 design
- ✅ Clean Architecture
- ✅ Offline support

Happy coding! 🌤️☔🌈

