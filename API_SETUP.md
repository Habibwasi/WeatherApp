# API Configuration Guide

## Getting Your OpenWeatherMap API Key

### Step 1: Create an Account
1. Go to [https://openweathermap.org/](https://openweathermap.org/)
2. Click **Sign In** or **Sign Up** (top right)
3. Create a free account with your email

### Step 2: Get Your API Key
1. After logging in, go to your profile
2. Click on **API keys** tab
3. You'll see a default API key already generated
4. Copy this key (or generate a new one)

**Important:** New API keys take 10-15 minutes to activate!

### Step 3: Add to Project

#### Option A: Via build.gradle.kts (Recommended for Development)
1. Open `app/build.gradle.kts`
2. Find line with `WEATHER_API_KEY`
3. Replace `YOUR_API_KEY_HERE` with your actual key

```kotlin
buildConfigField("String", "WEATHER_API_KEY", "\"abc123yourkey456\"")
```

#### Option B: Via local.properties (Recommended for Production)
For better security (especially if sharing code):

1. Open `local.properties` file (in project root)
2. Add this line:
```properties
WEATHER_API_KEY=abc123yourkey456
```

3. Update `app/build.gradle.kts`:
```kotlin
// At the top of the file
import java.util.Properties
import java.io.FileInputStream

android {
    // ... other config ...
    
    defaultConfig {
        // ... other config ...
        
        // Load API key from local.properties
        val properties = Properties()
        properties.load(FileInputStream(rootProject.file("local.properties")))
        val apiKey = properties.getProperty("WEATHER_API_KEY", "")
        
        buildConfigField("String", "WEATHER_API_KEY", "\"$apiKey\"")
    }
}
```

## Free API Limits

OpenWeatherMap free tier includes:
- ✅ 1,000 API calls per day
- ✅ 60 calls per minute
- ✅ Current weather data
- ✅ 5-day / 3-hour forecast
- ❌ 16-day forecast (paid)
- ❌ Historical data (paid)

## Testing Your API Key

Test your key with curl or browser:

### Current Weather
```
https://api.openweathermap.org/data/2.5/weather?q=London&appid=YOUR_API_KEY&units=metric
```

### 5-Day Forecast
```
https://api.openweathermap.org/data/2.5/forecast?q=London&appid=YOUR_API_KEY&units=metric
```

If you see JSON response with weather data, your key is working! ✅

If you see `{"cod":401, "message": "Invalid API key"}`, check:
- Key is correctly copied
- Wait 10-15 minutes if just created
- No extra spaces in the key

## Alternative Weather APIs

If you prefer other services:

### WeatherAPI.com
- Free: 1M calls/month
- URL: `http://api.weatherapi.com/v1/current.json`
- [Get Key](https://www.weatherapi.com/signup.aspx)

### Visual Crossing
- Free: 1,000 calls/day
- URL: `https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline`
- [Get Key](https://www.visualcrossing.com/sign-up)

### To Use Different API
1. Update `WeatherApiService.kt` in shared module
2. Change BASE_URL constant
3. Update data models to match API response
4. Update API key in build.gradle.kts

## Security Best Practices

⚠️ **Never commit API keys to Git!**

Add to `.gitignore`:
```
local.properties
**/BuildConfig.kt
**/BuildConfig.java
```

For production apps:
- Use backend proxy to hide API key
- Implement key rotation
- Monitor usage for anomalies
- Use environment variables in CI/CD

## Troubleshooting

### "Invalid API key" Error
- Wait 15 minutes after creating key
- Check for typos or extra spaces
- Verify key is active in OpenWeatherMap dashboard

### "API key quota exceeded"
- Free tier: 1,000 calls/day limit reached
- Wait 24 hours or upgrade plan
- Implement caching to reduce calls

### No Data Returned
- Check internet connection
- Verify INTERNET permission in AndroidManifest.xml
- Check Logcat for network errors
- Test API endpoint in browser first

## Example API Response

### Current Weather
```json
{
  "coord": {"lon": -0.1257, "lat": 51.5085},
  "weather": [{"id": 800, "main": "Clear", "description": "clear sky", "icon": "01d"}],
  "main": {
    "temp": 15.5,
    "feels_like": 14.8,
    "temp_min": 14.2,
    "temp_max": 16.7,
    "pressure": 1013,
    "humidity": 72
  },
  "wind": {"speed": 3.5, "deg": 180},
  "name": "London",
  "cod": 200
}
```

This response is automatically parsed by the app's data models! 🎉

