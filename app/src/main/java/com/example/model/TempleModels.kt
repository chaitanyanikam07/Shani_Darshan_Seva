package com.example.model

import androidx.annotation.DrawableRes

enum class CrowdLevel {
    LOW,
    MEDIUM,
    HIGH,
    VERY_HIGH
}

data class CrowdAssessment(
    val level: CrowdLevel,
    val isSaturday: Boolean,
    val estimatedWait: LocalizedText,
    val summary: LocalizedText,
    val bestTimeRecommendation: LocalizedText,
    val lastCheckedIst: String,
    val isLiveSensorAvailable: Boolean = false
)

data class AartiTimingItem(
    val id: String,
    val name: LocalizedText,
    val displayTime: String,
    val hour24: Int,
    val minute: Int,
    val description: LocalizedText,
    val reminderOffsetMinutes: Int = 15
)

data class FestivalScheduleItem(
    val id: String,
    val title: LocalizedText,
    val timingNote: LocalizedText,
    val details: LocalizedText
)

data class HotelItem(
    val id: String,
    val name: LocalizedText,
    val category: LocalizedText,
    val distanceMeters: Int,
    val latitude: Double,
    val longitude: Double,
    val priceGuidance: LocalizedText,
    val contactNote: LocalizedText,
    val phoneNumber: String?,
    val amenities: List<LocalizedText>,
    val description: LocalizedText,
    @DrawableRes val imageRes: Int,
    val isFeatured: Boolean = false
)

data class FoodPlaceItem(
    val id: String,
    val name: LocalizedText,
    val category: LocalizedText,
    val distanceMeters: Int,
    val latitude: Double,
    val longitude: Double,
    val mealAvailability: List<LocalizedText>,
    val specialties: List<LocalizedText>,
    val priceGuidance: LocalizedText,
    val timings: LocalizedText,
    val isPureVeg: Boolean,
    val isMaharashtrian: Boolean,
    val description: LocalizedText,
    @DrawableRes val imageRes: Int,
    val isFeatured: Boolean = false
)

enum class MapCategory {
    ALL,
    TEMPLE,
    HOTEL,
    FOOD,
    PARKING,
    FACILITIES,
    MEDICAL,
    TRANSIT,
    ATTRACTION
}

data class MapPinItem(
    val id: String,
    val name: LocalizedText,
    val category: MapCategory,
    val latitude: Double,
    val longitude: Double,
    val address: LocalizedText,
    val details: LocalizedText,
    val distanceFromTempleMeters: Int,
    @DrawableRes val imageRes: Int
)

enum class FactClassification {
    RELIGIOUS_TRADITION,
    DOCUMENTED_CONTEXT
}

data class HistoryChapter(
    val id: String,
    val number: Int,
    val title: LocalizedText,
    val classification: FactClassification,
    val summary: LocalizedText,
    val body: LocalizedText,
    @DrawableRes val imageRes: Int,
    val imageCaption: LocalizedText
)

enum class GalleryCategory {
    ALL,
    TEMPLE,
    SHANI_DEV,
    SURROUNDINGS,
    FOOD,
    HOTELS,
    FESTIVALS
}

data class GalleryPhotoItem(
    val id: String,
    val title: LocalizedText,
    val description: LocalizedText,
    val category: GalleryCategory,
    val credit: LocalizedText,
    @DrawableRes val imageRes: Int
)

data class HourlyWeatherItem(
    val timeLabel: String,
    val temperatureC: Double,
    val rainProbability: Int,
    val weatherCode: Int
)

data class DailyWeatherItem(
    val dayLabel: String,
    val maxTempC: Double,
    val minTempC: Double,
    val rainProbability: Int,
    val precipitationMm: Double,
    val weatherCode: Int
)

enum class WeatherAlertSeverity {
    ADVISORY,
    WARNING
}

data class WeatherAlertItem(
    val title: LocalizedText,
    val message: LocalizedText,
    val severity: WeatherAlertSeverity
)

data class LiveWeatherData(
    val temperatureC: Double,
    val feelsLikeC: Double,
    val humidityPercent: Int,
    val windSpeedKmh: Double,
    val cloudCoverPercent: Int,
    val precipitationMm: Double,
    val rainProbabilityPercent: Int,
    val weatherCode: Int,
    val sunriseTime: String,
    val sunsetTime: String,
    val fetchedAtIst: String,
    val hourly: List<HourlyWeatherItem>,
    val daily: List<DailyWeatherItem>,
    val alerts: List<WeatherAlertItem>
)

sealed interface WeatherUiState {
    data object Loading : WeatherUiState
    data class Success(val data: LiveWeatherData) : WeatherUiState
    data class Error(val message: LocalizedText) : WeatherUiState
}

data class NotificationPreferences(
    val morningAartiEnabled: Boolean = false,
    val middayAartiEnabled: Boolean = false,
    val eveningAartiEnabled: Boolean = false,
    val saturdayCrowdAlertEnabled: Boolean = false
)

data class UserLocationState(
    val latitude: Double,
    val longitude: Double,
    val distanceToTempleKm: Double
)
