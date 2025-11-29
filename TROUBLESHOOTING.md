# Troubleshooting Guide 🔧

## Common Issues and Solutions

### 🔴 Issue: "Unresolved reference" errors everywhere

**Symptom**: Red errors in IDE for Compose, Koin, domain classes, etc.

**Cause**: Gradle hasn't synced yet or sync failed

**Solution**:
1. Click **File** → **Sync Project with Gradle Files**
2. Wait for sync to complete (can take 2-5 minutes first time)
3. If sync fails, check error messages in Build tab
4. Try **File** → **Invalidate Caches** → **Invalidate and Restart**

---

### 🔴 Issue: Gradle sync fails

**Symptom**: Errors during Gradle sync

**Solutions**:

#### Check Android Studio Version
- Need Android Studio Hedgehog (2023.1.1) or later
- Room KMP requires recent IDE version
- Update: **Help** → **Check for Updates**

#### Check Internet Connection
- Gradle needs to download dependencies
- Check firewall/proxy settings
- Try: **File** → **Settings** → **HTTP Proxy**

#### Clean Gradle Cache
```powershell
cd C:\Users\habib\AndroidStudioProjects\WeatherApp
./gradlew clean
./gradlew build --refresh-dependencies
```

#### Reset Gradle
- Delete `.gradle` folder in project root
- Delete `.idea` folder
- Restart Android Studio
- Sync again

---

### 🔴 Issue: BuildConfig not found

**Symptom**: `Unresolved reference: BuildConfig`

**Cause**: Project hasn't been built yet

**Solution**:
1. Add your API key to `app/build.gradle.kts`
2. **Build** → **Rebuild Project**
3. BuildConfig will be generated during build

---

### 🔴 Issue: "Cannot resolve symbol 'domain'"

**Symptom**: Can't import classes from shared module

**Cause**: Shared module not built or not linked

**Solution**:
1. Check `settings.gradle.kts` includes `:shared`
2. Sync Gradle
3. **Build** → **Make Project**
4. Check `app/build.gradle.kts` has `implementation(project(":shared"))`

---

### 🔴 Issue: Room compiler errors

**Symptom**: KSP errors about Room

**Possible Solutions**:

#### Update KSP Version
Ensure `libs.versions.toml` has matching versions:
```toml
kotlin = "2.0.21"
ksp = "2.0.21-1.0.28"
```

#### Clean and Rebuild
```
Build → Clean Project
Build → Rebuild Project
```

#### Check KSP Plugin
In `build.gradle.kts` (root):
```kotlin
alias(libs.plugins.ksp) apply false
```

In `shared/build.gradle.kts`:
```kotlin
alias(libs.plugins.ksp)
```

---

### 🔴 Issue: API returns 401 (Invalid API key)

**Symptom**: App runs but shows error, Logcat shows 401

**Solutions**:

#### Wait for Key Activation
- New keys take 10-15 minutes to activate
- Check OpenWeatherMap dashboard

#### Verify Key in Build File
```kotlin
buildConfigField("String", "WEATHER_API_KEY", "\"your_key_here\"")
```
- No extra spaces
- Wrapped in escaped quotes
- Replace entire YOUR_API_KEY_HERE

#### Test Key Manually
Open in browser:
```
https://api.openweathermap.org/data/2.5/weather?q=London&appid=YOUR_KEY
```

---

### 🔴 Issue: App crashes on launch

**Symptom**: App installs but crashes immediately

**Check Logcat** for:

#### Koin Initialization Error
- Check `AndroidManifest.xml` has `android:name=".WeatherApp"`
- Verify `WeatherApp.kt` exists in correct package

#### Missing Dependencies
- Rebuild project
- Check all dependencies downloaded

#### Database Error
- Check Room version compatibility
- Verify KSP is applied correctly

---

### 🔴 Issue: No internet connection error

**Symptom**: Can't fetch weather data

**Solutions**:

#### Check Permissions
`AndroidManifest.xml` should have:
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

#### Check Network
- Test on real device with mobile data
- Emulator: check network settings
- Firewall may block emulator

#### Check Logcat
```
Filter by: "ktor" or "http"
```

---

### 🔴 Issue: Compose not working

**Symptom**: Compose imports fail

**Solutions**:

#### Check Plugin
`app/build.gradle.kts` needs:
```kotlin
alias(libs.plugins.compose.compiler)
```

#### Check Build Features
```kotlin
buildFeatures {
    compose = true
    buildConfig = true
}
```

#### Check BOM
```kotlin
implementation(platform(libs.androidx.compose.bom))
```

---

### 🔴 Issue: minSdk version conflict

**Symptom**: Build error about SDK versions

**Solution**:
Adjust in `app/build.gradle.kts`:
```kotlin
defaultConfig {
    minSdk = 24  // Change from 35 if needed
    targetSdk = 36
}
```

And in `shared/build.gradle.kts`:
```kotlin
android {
    compileSdk = 36
    defaultConfig {
        minSdk = 24
    }
}
```

---

## Verification Steps

### ✅ After Gradle Sync
- [ ] No red errors in Build tab
- [ ] Dependencies downloaded
- [ ] Shared module recognized

### ✅ After Adding API Key
- [ ] BuildConfig field added
- [ ] No syntax errors in build.gradle.kts

### ✅ After Build
- [ ] Build successful (green checkmark)
- [ ] BuildConfig.kt generated
- [ ] APK created

### ✅ After Install
- [ ] App icon appears on device
- [ ] App launches without crash
- [ ] UI shows search bar

### ✅ After Search
- [ ] Network request made (check Logcat)
- [ ] Data displayed
- [ ] Forecast appears

---

## Debug Commands

### View Gradle Tasks
```powershell
./gradlew tasks
```

### Clean Build
```powershell
./gradlew clean build
```

### Check Dependencies
```powershell
./gradlew :app:dependencies
./gradlew :shared:dependencies
```

### Run Tests
```powershell
./gradlew test
```

---

## Logcat Filters

### Network Issues
```
package:com.example.weatherapp tag:ktor
```

### Room Database
```
package:com.example.weatherapp tag:Room
```

### Koin DI
```
package:com.example.weatherapp tag:Koin
```

### App Crashes
```
package:com.example.weatherapp level:error
```

---

## File Locations

### If files are missing, create them:

**AndroidManifest.xml**:
```
app/src/main/AndroidManifest.xml
```

**WeatherApp.kt**:
```
app/src/main/java/com/example/weatherapp/WeatherApp.kt
```

**MainActivity.kt**:
```
app/src/main/java/com/example/weatherapp/MainActivity.kt
```

**libs.versions.toml**:
```
gradle/libs.versions.toml
```

---

## Quick Fixes Checklist

When something doesn't work:
1. [ ] Sync Gradle
2. [ ] Clean Project
3. [ ] Rebuild Project
4. [ ] Invalidate Caches & Restart
5. [ ] Check Logcat for errors
6. [ ] Verify API key is correct
7. [ ] Check internet connection
8. [ ] Test on different device/emulator

---

## Getting Help

### Check Documentation
1. `README.md` - Project overview
2. `QUICKSTART.md` - Fast setup
3. `SETUP.md` - Detailed guide
4. `API_SETUP.md` - API configuration
5. `IMPLEMENTATION_SUMMARY.md` - What's included

### Online Resources
- [Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html)
- [Ktor Documentation](https://ktor.io/docs/)
- [Room Documentation](https://developer.android.com/training/data-storage/room)
- [Koin Documentation](https://insert-koin.io/)
- [Compose Documentation](https://developer.android.com/jetpack/compose)

### Community
- [Kotlin Slack](https://surveys.jetbrains.com/s3/kotlin-slack-sign-up)
- [Stack Overflow](https://stackoverflow.com/questions/tagged/kotlin-multiplatform)
- [Reddit r/Kotlin](https://www.reddit.com/r/Kotlin/)

---

## Still Having Issues?

### Collect Information
1. Android Studio version
2. Gradle version
3. Full error message from Build tab
4. Logcat output
5. What you've tried so far

### Common Last Resorts
1. Delete `.gradle` and `.idea` folders
2. Delete `build` folders in all modules
3. Restart computer
4. Reinstall Android Studio
5. Create new project and copy code

---

**Most issues are resolved by Gradle sync + rebuild!** 🎯

