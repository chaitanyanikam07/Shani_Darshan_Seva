package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import com.example.model.NotificationPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.shaniDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "shani_shingnapur_prefs"
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("app_language")
        val MORNING_AARTI = booleanPreferencesKey("alert_morning_aarti")
        val MIDDAY_AARTI = booleanPreferencesKey("alert_midday_aarti")
        val EVENING_AARTI = booleanPreferencesKey("alert_evening_aarti")
        val SATURDAY_CROWD = booleanPreferencesKey("alert_saturday_crowd")
    }

    val languageFlow: Flow<AppLanguage> = context.shaniDataStore.data.map { prefs ->
        AppLanguage.fromCode(prefs[Keys.LANGUAGE])
    }

    val notificationPrefsFlow: Flow<NotificationPreferences> = context.shaniDataStore.data.map { prefs ->
        NotificationPreferences(
            morningAartiEnabled = prefs[Keys.MORNING_AARTI] ?: false,
            middayAartiEnabled = prefs[Keys.MIDDAY_AARTI] ?: false,
            eveningAartiEnabled = prefs[Keys.EVENING_AARTI] ?: false,
            saturdayCrowdAlertEnabled = prefs[Keys.SATURDAY_CROWD] ?: false
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.shaniDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
        }
    }

    suspend fun updateNotificationPref(
        morning: Boolean? = null,
        midday: Boolean? = null,
        evening: Boolean? = null,
        saturdayCrowd: Boolean? = null
    ) {
        context.shaniDataStore.edit { prefs ->
            morning?.let { prefs[Keys.MORNING_AARTI] = it }
            midday?.let { prefs[Keys.MIDDAY_AARTI] = it }
            evening?.let { prefs[Keys.EVENING_AARTI] = it }
            saturdayCrowd?.let { prefs[Keys.SATURDAY_CROWD] = it }
        }
    }
}
