# Setup Checklist ✓

## Pre-Launch Checklist

Follow this checklist to ensure everything is set up correctly before running the app.

### 1. Prerequisites ✓
- [ ] Android Studio Hedgehog (2023.1.1) or later installed
- [ ] Internet connection available
- [ ] Android SDK installed and updated
- [ ] Emulator created or physical device connected

### 2. Gradle Configuration ✓
- [ ] Opened project in Android Studio
- [ ] Clicked **File** → **Sync Project with Gradle Files**
- [ ] Gradle sync completed successfully (no errors in Build tab)
- [ ] All dependencies downloaded

**Common Issues:**
- If sync fails, see `TROUBLESHOOTING.md`
- May take 2-5 minutes on first sync
- Check internet connection if stuck

### 3. API Key Setup ✓
- [ ] Signed up at [OpenWeatherMap.org](https://openweathermap.org/api)
- [ ] Obtained free API key from dashboard
- [ ] Waited 10-15 minutes for key activation
- [ ] Tested key works (visit: `https://api.openweathermap.org/data/2.5/weather?q=London&appid=YOUR_KEY`)

### 4. Configure API Key ✓
- [ ] Opened `app/build.gradle.kts`
- [ ] Found line 19: `buildConfigField("String", "WEATHER_API_KEY", "\"YOUR_API_KEY_HERE\"")`
- [ ] Replaced `YOUR_API_KEY_HERE` with actual API key
- [ ] Saved file
- [ ] Re-synced Gradle (File → Sync Project)

**Example:**
```kotlin
buildConfigField("String", "WEATHER_API_KEY", "\"abc123def456ghi789\"")
```

### 5. Build Project ✓
- [ ] Clicked **Build** → **Clean Project**
- [ ] Clicked **Build** → **Rebuild Project**
- [ ] Build completed successfully (green checkmark)
- [ ] No errors in Build tab
- [ ] `BuildConfig` class generated

**If Build Fails:**
- Check `TROUBLESHOOTING.md`
- Verify API key added correctly
- Try **File** → **Invalidate Caches** → **Restart**

### 6. Verify Files Exist ✓

Check these critical files are present:

#### Shared Module
- [ ] `shared/build.gradle.kts`
- [ ] `shared/src/commonMain/kotlin/com/example/weatherapp/data/remote/WeatherApiService.kt`
- [ ] `shared/src/commonMain/kotlin/com/example/weatherapp/data/local/WeatherDatabase.kt`
- [ ] `shared/src/commonMain/kotlin/com/example/weatherapp/data/repository/WeatherRepositoryImpl.kt`
- [ ] `shared/src/commonMain/kotlin/com/example/weatherapp/di/KoinModule.kt`
- [ ] `shared/src/androidMain/kotlin/com/example/weatherapp/data/local/DatabaseBuilder.android.kt`

#### App Module
- [ ] `app/build.gradle.kts`
- [ ] `app/src/main/AndroidManifest.xml`
- [ ] `app/src/main/java/com/example/weatherapp/WeatherApp.kt`
- [ ] `app/src/main/java/com/example/weatherapp/MainActivity.kt`
- [ ] `app/src/main/java/com/example/weatherapp/presentation/WeatherViewModel.kt`
- [ ] `app/src/main/java/com/example/weatherapp/presentation/WeatherScreen.kt`

#### Configuration
- [ ] `gradle/libs.versions.toml`
- [ ] `settings.gradle.kts`
- [ ] `build.gradle.kts` (root)

### 7. AndroidManifest Verification ✓
- [ ] `AndroidManifest.xml` has `android:name=".WeatherApp"`
- [ ] `INTERNET` permission declared
- [ ] `ACCESS_NETWORK_STATE` permission declared
- [ ] MainActivity declared with LAUNCHER intent

### 8. Dependencies Check ✓

Verify in `libs.versions.toml`:
- [ ] Kotlin 2.0.21
- [ ] Ktor 3.0.1
- [ ] Room 2.7.0-alpha11
- [ ] Koin 4.0.0
- [ ] Compose BOM 2024.11.00

### 9. Run Configuration ✓
- [ ] Device/Emulator is running
- [ ] Selected device in toolbar
- [ ] Run configuration set to "app"
- [ ] Green Run button (▶️) is active

### 10. Launch App ✓
- [ ] Clicked Run button (▶️) or pressed `Shift+F10`
- [ ] App installed on device
- [ ] App icon visible in launcher
- [ ] App launched without crash
- [ ] UI displayed with search bar

---

## Post-Launch Testing ✓

After the app launches successfully:

### Basic Functionality
- [ ] Search bar is visible and responsive
- [ ] Typed "London" in search bar
- [ ] Clicked search icon (🔍)
- [ ] Loading indicator appeared
- [ ] Current weather data displayed
- [ ] Forecast list appeared
- [ ] Can scroll forecast horizontally

### Data Display
- [ ] City name shows correctly
- [ ] Country code displayed
- [ ] Temperature in °C shown
- [ ] Weather description visible
- [ ] All weather details present (humidity, wind, etc.)
- [ ] Sunrise/sunset times displayed

### Additional Tests
- [ ] Searched for different city (e.g., "Tokyo")
- [ ] New data loaded successfully
- [ ] Previously searched cities saved
- [ ] Clicked on saved city to reload
- [ ] Enabled airplane mode → cached data shown
- [ ] Error handling works (searched for "asdfghjkl")

---

## Troubleshooting Quick Reference

### ❌ Gradle Sync Fails
→ See `TROUBLESHOOTING.md` section "Gradle sync fails"

### ❌ Build Errors
→ Check API key is correct
→ Try Clean + Rebuild
→ Invalidate Caches & Restart

### ❌ App Crashes on Launch
→ Check Logcat for errors
→ Verify `WeatherApp` in AndroidManifest
→ Ensure Koin modules loaded

### ❌ No Weather Data
→ Wait 15 min after creating API key
→ Check internet connection
→ Verify INTERNET permission
→ Test API key in browser

### ❌ Unresolved References
→ Sync Gradle files
→ Rebuild project
→ Check shared module linked

---

## Success Criteria ✅

You're ready to proceed when ALL of these are true:

✅ Gradle synced without errors  
✅ Build successful  
✅ App launches  
✅ Search returns weather data  
✅ Forecast displays  
✅ No crashes  
✅ Logcat shows no errors  

---

## Next Steps

Once everything is working:

### Customize Your App
1. Change colors in `ui/theme/Color.kt`
2. Modify UI layout in `WeatherScreen.kt`
3. Add more cities to favorites
4. Implement additional features

### Learn More
- Read `IMPLEMENTATION_SUMMARY.md` for architecture details
- Check `PROJECT_OVERVIEW.md` for technology stack
- Explore the shared module for KMP concepts

### Enhance Features
- Add location-based weather
- Implement weather icons
- Create home screen widget
- Add multiple cities support
- Build iOS app (shared code ready!)

---

## Documentation Quick Links

- **Quick Start**: `QUICKSTART.md`
- **Setup Guide**: `SETUP.md`
- **API Configuration**: `API_SETUP.md`
- **Troubleshooting**: `TROUBLESHOOTING.md`
- **Implementation Details**: `IMPLEMENTATION_SUMMARY.md`
- **Project Overview**: `PROJECT_OVERVIEW.md`

---

## Completion Status

Mark when completed:

- [ ] All prerequisites met
- [ ] Gradle synced successfully
- [ ] API key configured
- [ ] Project built without errors
- [ ] App runs on device
- [ ] Weather data loads correctly
- [ ] All tests passed
- [ ] Ready for customization

---

**Congratulations! You now have a fully functional KMP Weather App!** 🎉

Happy coding! ☀️🌧️⛈️🌈

