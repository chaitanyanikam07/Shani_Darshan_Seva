package com.example.viewmodel

import android.annotation.SuppressLint
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.PreferencesRepository
import com.example.data.TempleDataRepository
import com.example.data.WeatherRepository
import com.example.model.AartiTimingItem
import com.example.model.AppLanguage
import com.example.model.CrowdAssessment
import com.example.model.LocalizedText
import com.example.model.NotificationPreferences
import com.example.model.UserLocationState
import com.example.model.WeatherUiState
import com.example.notifications.AartiNotificationScheduler
import com.example.util.ExternalIntents
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

data class LiveClockState(
    val dateFormatted: String = "",
    val timeFormatted: String = "",
    val dayOfWeekShort: String = "",
    val nextAarti: AartiTimingItem = TempleDataRepository.dailyAartiSchedule.first(),
    val countdownText: String = "--:--:--",
    val isSaturday: Boolean = false
)

class ShaniGuideViewModel(application: Application) : AndroidViewModel(application) {

    private val preferencesRepository = PreferencesRepository(application)
    private val weatherRepository = WeatherRepository()
    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(application)

    val language: StateFlow<AppLanguage> = preferencesRepository.languageFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AppLanguage.EN)

    val notificationPrefs: StateFlow<NotificationPreferences> =
        preferencesRepository.notificationPrefsFlow
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), NotificationPreferences())

    private val _clockState = MutableStateFlow(computeClockState())
    val clockState: StateFlow<LiveClockState> = _clockState.asStateFlow()

    private val _crowdState = MutableStateFlow(TempleDataRepository.evaluateCurrentCrowd())
    val crowdState: StateFlow<CrowdAssessment> = _crowdState.asStateFlow()

    private val _weatherState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val weatherState: StateFlow<WeatherUiState> = _weatherState.asStateFlow()

    private val _userLocation = MutableStateFlow<UserLocationState?>(null)
    val userLocation: StateFlow<UserLocationState?> = _userLocation.asStateFlow()

    private val _locationStatusMessage = MutableStateFlow<String?>(null)
    val locationStatusMessage: StateFlow<String?> = _locationStatusMessage.asStateFlow()

    init {
        startLiveIstTicker()
        refreshWeather()
    }

    private fun startLiveIstTicker() {
        viewModelScope.launch {
            var tickCount = 0
            while (true) {
                val now = Calendar.getInstance(TimeZone.getTimeZone("Asia/Kolkata"))
                _clockState.value = computeClockState(now)
                if (tickCount % 60 == 0) {
                    _crowdState.value = TempleDataRepository.evaluateCurrentCrowd(now)
                }
                tickCount++
                delay(1000L)
            }
        }
    }

    private fun computeClockState(
        now: Calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Kolkata"))
    ): LiveClockState {
        val tz = TimeZone.getTimeZone("Asia/Kolkata")
        val dateStr = SimpleDateFormat("EEE, dd MMM yyyy", Locale.ENGLISH).apply {
            timeZone = tz
        }.format(now.time)
        val timeStr = SimpleDateFormat("hh:mm:ss a", Locale.ENGLISH).apply {
            timeZone = tz
        }.format(now.time)
        val dayShort = SimpleDateFormat("EEEE", Locale.ENGLISH).apply {
            timeZone = tz
        }.format(now.time)

        val nowSeconds = now.get(Calendar.HOUR_OF_DAY) * 3600 +
            now.get(Calendar.MINUTE) * 60 +
            now.get(Calendar.SECOND)

        val schedule = TempleDataRepository.dailyAartiSchedule
        var chosenAarti = schedule.first()
        var secondsUntil = Int.MAX_VALUE

        for (item in schedule) {
            val itemSeconds = item.hour24 * 3600 + item.minute * 60
            val diff = if (itemSeconds > nowSeconds) {
                itemSeconds - nowSeconds
            } else {
                (24 * 3600 - nowSeconds) + itemSeconds
            }
            if (diff < secondsUntil) {
                secondsUntil = diff
                chosenAarti = item
            }
        }

        val hours = secondsUntil / 3600
        val mins = (secondsUntil % 3600) / 60
        val secs = secondsUntil % 60
        val countdown = String.format(Locale.ENGLISH, "%02dh %02dm %02ds", hours, mins, secs)

        return LiveClockState(
            dateFormatted = dateStr,
            timeFormatted = timeStr,
            dayOfWeekShort = dayShort,
            nextAarti = chosenAarti,
            countdownText = countdown,
            isSaturday = now.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY
        )
    }

    fun setLanguage(newLanguage: AppLanguage) {
        viewModelScope.launch {
            preferencesRepository.setLanguage(newLanguage)
        }
    }

    fun refreshCrowdAssessment() {
        _crowdState.value = TempleDataRepository.evaluateCurrentCrowd()
    }

    fun refreshWeather() {
        viewModelScope.launch {
            _weatherState.value = WeatherUiState.Loading
            try {
                val liveData = weatherRepository.fetchLiveWeather()
                _weatherState.value = WeatherUiState.Success(liveData)
            } catch (e: Exception) {
                _weatherState.value = WeatherUiState.Error(
                    LocalizedText(
                        en = "Unable to fetch live weather for PIN 414105. Check internet connection and tap Retry.",
                        mr = "पिन ४१४१०५ चे थेट हवामान लोड होऊ शकले नाही. इंटरनेट तपासा आणि पुन्हा प्रयत्न करा.",
                        hi = "पिन 414105 का लाइव मौसम लोड नहीं हो सका। इंटरनेट जांचें और पुनः प्रयास करें।"
                    )
                )
            }
        }
    }

    fun toggleMorningAartiAlert(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.updateNotificationPref(morning = enabled)
            val ctx = getApplication<Application>()
            if (enabled) {
                AartiNotificationScheduler.scheduleDailyAartiReminder(
                    context = ctx,
                    requestCode = AartiNotificationScheduler.REQ_MORNING_AARTI,
                    hourIst = 3,
                    minuteIst = 45,
                    title = "Morning Aarti in 15 Minutes (4:00 AM)",
                    body = "Shri Shani Shingnapur Kakad Aarti starts at 4:00 AM IST. Om Sham Shanicharaya Namah."
                )
            } else {
                AartiNotificationScheduler.cancelReminder(ctx, AartiNotificationScheduler.REQ_MORNING_AARTI)
            }
        }
    }

    fun toggleMiddayAartiAlert(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.updateNotificationPref(midday = enabled)
            val ctx = getApplication<Application>()
            if (enabled) {
                AartiNotificationScheduler.scheduleDailyAartiReminder(
                    context = ctx,
                    requestCode = AartiNotificationScheduler.REQ_MIDDAY_AARTI,
                    hourIst = 11,
                    minuteIst = 40,
                    title = "Midday Aarti in 15 Minutes (11:55 AM)",
                    body = "Shri Shani Shingnapur Madhyanha Aarti begins at 11:55 AM IST."
                )
            } else {
                AartiNotificationScheduler.cancelReminder(ctx, AartiNotificationScheduler.REQ_MIDDAY_AARTI)
            }
        }
    }

    fun toggleEveningAartiAlert(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.updateNotificationPref(evening = enabled)
            val ctx = getApplication<Application>()
            if (enabled) {
                AartiNotificationScheduler.scheduleDailyAartiReminder(
                    context = ctx,
                    requestCode = AartiNotificationScheduler.REQ_EVENING_AARTI,
                    hourIst = 17,
                    minuteIst = 45,
                    title = "Evening Aarti in 15 Minutes (6:00 PM)",
                    body = "Shri Shani Shingnapur Sandhya Aarti & Deepotsav begins at 6:00 PM IST."
                )
            } else {
                AartiNotificationScheduler.cancelReminder(ctx, AartiNotificationScheduler.REQ_EVENING_AARTI)
            }
        }
    }

    fun toggleSaturdayCrowdAlert(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.updateNotificationPref(saturdayCrowd = enabled)
            val ctx = getApplication<Application>()
            if (enabled) {
                AartiNotificationScheduler.scheduleSaturdayCrowdAlert(
                    context = ctx,
                    title = "Saturday High Crowd Alert – Shani Shingnapur",
                    body = "Heavy devotee rush expected tomorrow. Plan early morning Darshan before 5:30 AM."
                )
            } else {
                AartiNotificationScheduler.cancelReminder(ctx, AartiNotificationScheduler.REQ_SATURDAY_CROWD)
            }
        }
    }

    fun sendTestAlertNotification(): Boolean {
        val ctx = getApplication<Application>()
        val next = _clockState.value.nextAarti
        val lang = language.value
        return AartiNotificationScheduler.showNotificationNow(
            context = ctx,
            notificationId = 9001,
            title = "Shri Shani Shingnapur • ${next.name.get(lang)}",
            body = "Next Aarti at ${next.displayTime} IST (in ${_clockState.value.countdownText}). Om Sham Shanicharaya Namah."
        )
    }

    @SuppressLint("MissingPermission")
    fun fetchUserLocation() {
        _locationStatusMessage.value = null
        fusedLocationClient.getCurrentLocation(Priority.PRIORITY_BALANCED_POWER_ACCURACY, null)
            .addOnSuccessListener { location ->
                if (location != null) {
                    val dist = ExternalIntents.distanceKm(
                        location.latitude,
                        location.longitude,
                        TempleDataRepository.TEMPLE_LAT,
                        TempleDataRepository.TEMPLE_LON
                    )
                    _userLocation.value = UserLocationState(
                        latitude = location.latitude,
                        longitude = location.longitude,
                        distanceToTempleKm = dist
                    )
                } else {
                    fusedLocationClient.lastLocation.addOnSuccessListener { last ->
                        if (last != null) {
                            val dist = ExternalIntents.distanceKm(
                                last.latitude,
                                last.longitude,
                                TempleDataRepository.TEMPLE_LAT,
                                TempleDataRepository.TEMPLE_LON
                            )
                            _userLocation.value = UserLocationState(
                                latitude = last.latitude,
                                longitude = last.longitude,
                                distanceToTempleKm = dist
                            )
                        } else {
                            _locationStatusMessage.value = "GPS fix unavailable right now. Ensure device location is ON."
                        }
                    }
                }
            }
            .addOnFailureListener {
                _locationStatusMessage.value = "Could not retrieve current location."
            }
    }
}
