package com.example.data

import com.example.model.DailyWeatherItem
import com.example.model.HourlyWeatherItem
import com.example.model.LiveWeatherData
import com.example.model.LocalizedText
import com.example.model.WeatherAlertItem
import com.example.model.WeatherAlertSeverity
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.concurrent.TimeUnit

@JsonClass(generateAdapter = true)
data class OpenMeteoResponse(
    val current: OpenMeteoCurrent?,
    val hourly: OpenMeteoHourly?,
    val daily: OpenMeteoDaily?
)

@JsonClass(generateAdapter = true)
data class OpenMeteoCurrent(
    val time: String?,
    @Json(name = "temperature_2m") val temperature2m: Double?,
    @Json(name = "relative_humidity_2m") val relativeHumidity2m: Int?,
    @Json(name = "apparent_temperature") val apparentTemperature: Double?,
    val precipitation: Double?,
    @Json(name = "weather_code") val weatherCode: Int?,
    @Json(name = "cloud_cover") val cloudCover: Int?,
    @Json(name = "wind_speed_10m") val windSpeed10m: Double?
)

@JsonClass(generateAdapter = true)
data class OpenMeteoHourly(
    val time: List<String>?,
    @Json(name = "temperature_2m") val temperature2m: List<Double>?,
    @Json(name = "precipitation_probability") val precipitationProbability: List<Int>?,
    @Json(name = "weather_code") val weatherCode: List<Int>?
)

@JsonClass(generateAdapter = true)
data class OpenMeteoDaily(
    val time: List<String>?,
    @Json(name = "weather_code") val weatherCode: List<Int>?,
    @Json(name = "temperature_2m_max") val temperature2mMax: List<Double>?,
    @Json(name = "temperature_2m_min") val temperature2mMin: List<Double>?,
    val sunrise: List<String>?,
    val sunset: List<String>?,
    @Json(name = "precipitation_sum") val precipitationSum: List<Double>?,
    @Json(name = "precipitation_probability_max") val precipitationProbabilityMax: List<Int>?
)

interface OpenMeteoApiService {
    @GET("v1/forecast")
    suspend fun getShaniShingnapurWeather(
        @Query("latitude") latitude: Double = TempleDataRepository.TEMPLE_LAT,
        @Query("longitude") longitude: Double = TempleDataRepository.TEMPLE_LON,
        @Query("current") current: String = "temperature_2m,relative_humidity_2m,apparent_temperature,precipitation,weather_code,cloud_cover,wind_speed_10m",
        @Query("hourly") hourly: String = "temperature_2m,precipitation_probability,weather_code",
        @Query("daily") daily: String = "weather_code,temperature_2m_max,temperature_2m_min,sunrise,sunset,precipitation_sum,precipitation_probability_max",
        @Query("timezone") timezone: String = "Asia/Kolkata",
        @Query("forecast_days") forecastDays: Int = 7
    ): OpenMeteoResponse
}

class WeatherRepository {
    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .build()

    private val moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val api: OpenMeteoApiService = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/")
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
        .create(OpenMeteoApiService::class.java)

    suspend fun fetchLiveWeather(): LiveWeatherData {
        val response = api.getShaniShingnapurWeather()
        val current = response.current
            ?: throw IllegalStateException("Weather payload missing current conditions")

        val istZone = TimeZone.getTimeZone("Asia/Kolkata")
        val nowFormatted = SimpleDateFormat("hh:mm a, dd MMM", Locale.ENGLISH).apply {
            timeZone = istZone
        }.format(Date())

        val currentHourPrefix = SimpleDateFormat("yyyy-MM-dd'T'HH", Locale.ENGLISH).apply {
            timeZone = istZone
        }.format(Date())

        val hourlyTimes = response.hourly?.time.orEmpty()
        val hourlyTemps = response.hourly?.temperature2m.orEmpty()
        val hourlyRain = response.hourly?.precipitationProbability.orEmpty()
        val hourlyCodes = response.hourly?.weatherCode.orEmpty()

        val startIndex = hourlyTimes.indexOfFirst { it.startsWith(currentHourPrefix) }
            .takeIf { it >= 0 } ?: 0

        val next24Hours = (startIndex until minOf(startIndex + 24, hourlyTimes.size)).map { idx ->
            HourlyWeatherItem(
                timeLabel = formatIsoHour(hourlyTimes.getOrNull(idx).orEmpty()),
                temperatureC = hourlyTemps.getOrNull(idx) ?: current.temperature2m ?: 0.0,
                rainProbability = hourlyRain.getOrNull(idx) ?: 0,
                weatherCode = hourlyCodes.getOrNull(idx) ?: current.weatherCode ?: 0
            )
        }

        val dailyTimes = response.daily?.time.orEmpty()
        val dailyMax = response.daily?.temperature2mMax.orEmpty()
        val dailyMin = response.daily?.temperature2mMin.orEmpty()
        val dailyRainProb = response.daily?.precipitationProbabilityMax.orEmpty()
        val dailyPrecip = response.daily?.precipitationSum.orEmpty()
        val dailyCodes = response.daily?.weatherCode.orEmpty()

        val sevenDays = dailyTimes.indices.map { idx ->
            DailyWeatherItem(
                dayLabel = formatIsoDay(dailyTimes[idx], idx == 0),
                maxTempC = dailyMax.getOrNull(idx) ?: 0.0,
                minTempC = dailyMin.getOrNull(idx) ?: 0.0,
                rainProbability = dailyRainProb.getOrNull(idx) ?: 0,
                precipitationMm = dailyPrecip.getOrNull(idx) ?: 0.0,
                weatherCode = dailyCodes.getOrNull(idx) ?: 0
            )
        }

        val sunriseStr = formatIsoClock(response.daily?.sunrise?.firstOrNull().orEmpty())
        val sunsetStr = formatIsoClock(response.daily?.sunset?.firstOrNull().orEmpty())

        val tempC = current.temperature2m ?: 0.0
        val feelsLike = current.apparentTemperature ?: tempC
        val windKmh = current.windSpeed10m ?: 0.0
        val precipMm = current.precipitation ?: 0.0
        val currentRainProb = next24Hours.firstOrNull()?.rainProbability
            ?: dailyRainProb.firstOrNull() ?: 0
        val weatherCode = current.weatherCode ?: 0

        val alerts = buildWeatherAlerts(
            tempC = tempC,
            feelsLikeC = feelsLike,
            rainProb = maxOf(currentRainProb, sevenDays.firstOrNull()?.rainProbability ?: 0),
            precipMm = maxOf(precipMm, sevenDays.firstOrNull()?.precipitationMm ?: 0.0),
            windKmh = windKmh,
            weatherCode = weatherCode
        )

        return LiveWeatherData(
            temperatureC = tempC,
            feelsLikeC = feelsLike,
            humidityPercent = current.relativeHumidity2m ?: 0,
            windSpeedKmh = windKmh,
            cloudCoverPercent = current.cloudCover ?: 0,
            precipitationMm = precipMm,
            rainProbabilityPercent = currentRainProb,
            weatherCode = weatherCode,
            sunriseTime = sunriseStr,
            sunsetTime = sunsetStr,
            fetchedAtIst = nowFormatted,
            hourly = next24Hours,
            daily = sevenDays,
            alerts = alerts
        )
    }

    private fun buildWeatherAlerts(
        tempC: Double,
        feelsLikeC: Double,
        rainProb: Int,
        precipMm: Double,
        windKmh: Double,
        weatherCode: Int
    ): List<WeatherAlertItem> {
        val alerts = mutableListOf<WeatherAlertItem>()
        if (tempC >= 39.0 || feelsLikeC >= 41.0) {
            alerts += WeatherAlertItem(
                title = LocalizedText(
                    "Extreme Heat Advisory",
                    "उष्णतेचा तीव्र इशारा",
                    "अत्यधिक गर्मी की चेतावनी"
                ),
                message = LocalizedText(
                    "Open-air courtyard stone heats quickly. Carry drinking water, wear a cotton head covering, and plan darshan early morning or after sunset.",
                    "उघड्या गाभाऱ्यातील दगडी फरशी लवकर तापते. पिण्याचे पाणी सोबत ठेवा आणि पहाटे किंवा सूर्यास्तानंतर दर्शन घ्या.",
                    "खुले मंदिर प्रांगण का फर्श जल्दी गर्म होता है। पीने का पानी साथ रखें और सुबह जल्दी या शाम को दर्शन करें।"
                ),
                severity = WeatherAlertSeverity.WARNING
            )
        }
        if (weatherCode in listOf(65, 81, 82, 95, 96, 99) || precipMm >= 12.0 || rainProb >= 75) {
            alerts += WeatherAlertItem(
                title = LocalizedText(
                    "Heavy Rain / Open-Air Shrine Alert",
                    "मुसळधार पाऊस इशारा",
                    "भारी बारिश चेतावनी"
                ),
                message = LocalizedText(
                    "Shri Shani Dev's platform is open to the sky. Carry an umbrella or rainwear and watch for slippery stone walkways.",
                    "श्री शनी देवाचा चौथरा उघड्या आकाशाखाली आहे. छत्री किंवा रेनकोट सोबत ठेवा आणि निसरड्या फरशीवर जपून चाला.",
                    "श्री शनि देव का चबूतरा खुले आसमान के नीचे है। छाता या रेनकोट साथ रखें और गीले फर्श पर सावधानी से चलें।"
                ),
                severity = WeatherAlertSeverity.WARNING
            )
        } else if (rainProb >= 45 || precipMm >= 2.0) {
            alerts += WeatherAlertItem(
                title = LocalizedText(
                    "Rain Possibility Today",
                    "आज पावसाची शक्यता",
                    "आज बारिश की संभावना"
                ),
                message = LocalizedText(
                    "Light to moderate showers are possible around PIN 414105. Keep a compact umbrella handy for the open-air temple courtyard.",
                    "पिन ४१४१०५ परिसरात पावसाच्या सरींची शक्यता आहे. उघड्या मंदिर परिसरासाठी छत्री सोबत ठेवा.",
                    "पिन 414105 क्षेत्र में हल्की से मध्यम बारिश संभव है। खुले प्रांगण के लिए छाता साथ रखें।"
                ),
                severity = WeatherAlertSeverity.ADVISORY
            )
        }
        if (windKmh >= 35.0) {
            alerts += WeatherAlertItem(
                title = LocalizedText(
                    "Gusty Wind Advisory",
                    "वेगवान वाऱ्याचा इशारा",
                    "तेज हवा की चेतावनी"
                ),
                message = LocalizedText(
                    "Strong winds detected (${windKmh.toInt()} km/h). Secure personal belongings and light oil lamps carefully.",
                    "वेगवान वारे वाहत आहेत (${windKmh.toInt()} किमी/तास). वैयक्तिक साहित्य जपून ठेवा.",
                    "तेज हवाएं चल रही हैं (${windKmh.toInt()} किमी/घंटा)। अपने सामान और दीप प्रज्वलन में सावधानी रखें।"
                ),
                severity = WeatherAlertSeverity.ADVISORY
            )
        }
        return alerts
    }

    private fun formatIsoHour(iso: String): String {
        val part = iso.substringAfter("T", "")
        val hour = part.take(2).toIntOrNull() ?: return part
        val amPm = if (hour < 12) "AM" else "PM"
        val display12 = when {
            hour == 0 -> 12
            hour > 12 -> hour - 12
            else -> hour
        }
        return "$display12 $amPm"
    }

    private fun formatIsoClock(iso: String): String {
        val part = iso.substringAfter("T", "")
        if (part.length < 5) return "--:--"
        val hour = part.substring(0, 2).toIntOrNull() ?: return part
        val min = part.substring(3, 5)
        val amPm = if (hour < 12) "AM" else "PM"
        val display12 = when {
            hour == 0 -> 12
            hour > 12 -> hour - 12
            else -> hour
        }
        return "$display12:$min $amPm"
    }

    private fun formatIsoDay(isoDate: String, isToday: Boolean): String {
        if (isToday) return "Today"
        return try {
            val parser = SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH)
            val date = parser.parse(isoDate) ?: return isoDate
            SimpleDateFormat("EEE, dd MMM", Locale.ENGLISH).format(date)
        } catch (_: Exception) {
            isoDate
        }
    }
}
