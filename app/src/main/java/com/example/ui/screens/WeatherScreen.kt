package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbTwilight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.model.WeatherAlertSeverity
import com.example.model.WeatherUiState
import com.example.ui.components.SacredCard
import com.example.ui.components.SacredSectionTitle
import com.example.ui.components.SacredSubScreenHeader
import com.example.ui.components.weatherIconForCode
import com.example.ui.theme.AlertCrimson
import com.example.ui.theme.BrightGold
import com.example.ui.theme.InfoTeal
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianElevated
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SacredSaffron
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SkyIndigo
import com.example.ui.theme.SoftParchment
import com.example.ui.theme.TempleGold
import com.example.ui.theme.WarmIvory
import kotlin.math.roundToInt

@Composable
fun WeatherScreen(
    language: AppLanguage,
    weatherState: WeatherUiState,
    onRefresh: () -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                SacredSubScreenHeader(
                    title = AppStrings.currentWeather.get(language),
                    subtitle = AppStrings.templeSubtitle.get(language),
                    language = language,
                    onSelectLanguage = onSelectLanguage,
                    onBack = onBack
                )
            }

            when (weatherState) {
                is WeatherUiState.Loading -> {
                    item {
                        SacredCard(modifier = Modifier.padding(horizontal = 16.dp)) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 36.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                CircularProgressIndicator(color = TempleGold)
                                Spacer(modifier = Modifier.height(14.dp))
                                Text(
                                    text = "Fetching live weather for Shani Shingnapur (PIN 414105)...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = SoftParchment
                                )
                            }
                        }
                    }
                }

                is WeatherUiState.Error -> {
                    item {
                        SacredCard(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            borderColor = AlertCrimson.copy(alpha = 0.6f)
                        ) {
                            Text(
                                text = weatherState.message.get(language),
                                style = MaterialTheme.typography.bodyLarge,
                                color = WarmIvory
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Button(
                                onClick = onRefresh,
                                modifier = Modifier.testTag("weather_retry_btn"),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = TempleGold,
                                    contentColor = ObsidianVoid
                                )
                            ) {
                                Text(text = AppStrings.retry.get(language))
                            }
                        }
                    }
                }

                is WeatherUiState.Success -> {
                    val weather = weatherState.data

                    // Active Weather Alerts (if any)
                    if (weather.alerts.isNotEmpty()) {
                        items(weather.alerts) { alert ->
                            val isWarning = alert.severity == WeatherAlertSeverity.WARNING
                            SacredCard(
                                modifier = Modifier.padding(horizontal = 16.dp),
                                containerColor = if (isWarning) SaffronContainer else ObsidianElevated,
                                borderColor = if (isWarning) AlertCrimson else SacredSaffron
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = null,
                                        tint = if (isWarning) AlertCrimson else SacredSaffron
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = alert.title.get(language),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = WarmIvory
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = alert.message.get(language),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = SoftParchment
                                )
                            }
                        }
                    }

                    // Main Current Weather Hero Card
                    item {
                        Surface(
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(22.dp),
                            color = SkyIndigo,
                            border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.4f))
                        ) {
                            Column(
                                modifier = Modifier
                                    .background(
                                        Brush.verticalGradient(listOf(SkyIndigo, ObsidianCard))
                                    )
                                    .padding(20.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = "PIN 414105 • Live",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = BrightGold
                                        )
                                        Text(
                                            text = AppStrings.weatherConditionText(weather.weatherCode, language),
                                            style = MaterialTheme.typography.titleLarge,
                                            color = WarmIvory
                                        )
                                    }
                                    IconButton(
                                        onClick = onRefresh,
                                        modifier = Modifier.testTag("weather_refresh_btn")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Refresh,
                                            contentDescription = AppStrings.refresh.get(language),
                                            tint = TempleGold
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = weatherIconForCode(weather.weatherCode),
                                        contentDescription = null,
                                        tint = SacredSaffron,
                                        modifier = Modifier.size(54.dp)
                                    )
                                    Spacer(modifier = Modifier.width(16.dp))
                                    Column {
                                        Text(
                                            text = "${weather.temperatureC.roundToInt()}°C",
                                            style = MaterialTheme.typography.displayLarge,
                                            color = WarmIvory
                                        )
                                        Text(
                                            text = "${AppStrings.feelsLike.get(language)}: ${weather.feelsLikeC.roundToInt()}°C",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = SoftParchment
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "${AppStrings.lastUpdatedLabel.get(language)}: ${weather.fetchedAtIst}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SoftParchment
                                )
                            }
                        }
                    }

                    // Detailed Atmospheric Metrics Grid
                    item {
                        Column(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                WeatherMetricTile(
                                    icon = Icons.Default.WaterDrop,
                                    label = AppStrings.rainChance.get(language),
                                    value = "${weather.rainProbabilityPercent}% (${weather.precipitationMm} mm)",
                                    modifier = Modifier.weight(1f)
                                )
                                WeatherMetricTile(
                                    icon = Icons.Default.Thermostat,
                                    label = AppStrings.humidity.get(language),
                                    value = "${weather.humidityPercent}%",
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                WeatherMetricTile(
                                    icon = Icons.Default.Air,
                                    label = AppStrings.windSpeed.get(language),
                                    value = "${weather.windSpeedKmh.roundToInt()} km/h",
                                    modifier = Modifier.weight(1f)
                                )
                                WeatherMetricTile(
                                    icon = Icons.Default.Cloud,
                                    label = AppStrings.cloudCover.get(language),
                                    value = "${weather.cloudCoverPercent}%",
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                WeatherMetricTile(
                                    icon = Icons.Default.WbTwilight,
                                    label = AppStrings.sunrise.get(language),
                                    value = weather.sunriseTime,
                                    modifier = Modifier.weight(1f)
                                )
                                WeatherMetricTile(
                                    icon = Icons.Default.WbTwilight,
                                    label = AppStrings.sunset.get(language),
                                    value = weather.sunsetTime,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }

                    // 24-Hour Hourly Forecast
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            SacredSectionTitle(
                                title = AppStrings.hourlyForecast.get(language),
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                            LazyRow(
                                contentPadding = PaddingValues(horizontal = 16.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                items(weather.hourly) { hour ->
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = ObsidianCard,
                                        border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.22f))
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .width(78.dp)
                                                .padding(vertical = 12.dp, horizontal = 8.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                text = hour.timeLabel,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = SoftParchment
                                            )
                                            Spacer(modifier = Modifier.height(8.dp))
                                            Icon(
                                                imageVector = weatherIconForCode(hour.weatherCode),
                                                contentDescription = null,
                                                tint = SacredSaffron,
                                                modifier = Modifier.size(22.dp)
                                            )
                                            Spacer(modifier = Modifier.height(8.dp))
                                            Text(
                                                text = "${hour.temperatureC.roundToInt()}°C",
                                                style = MaterialTheme.typography.titleSmall,
                                                color = WarmIvory
                                            )
                                            Text(
                                                text = "${hour.rainProbability}%",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = InfoTeal
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // 7-Day Forecast
                    item {
                        SacredCard(modifier = Modifier.padding(horizontal = 16.dp)) {
                            SacredSectionTitle(title = AppStrings.sevenDayForecast.get(language))
                            Spacer(modifier = Modifier.height(12.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                weather.daily.forEach { day ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = day.dayLabel,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = WarmIvory,
                                            modifier = Modifier.weight(1.3f)
                                        )
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.weight(0.9f)
                                        ) {
                                            Icon(
                                                imageVector = weatherIconForCode(day.weatherCode),
                                                contentDescription = null,
                                                tint = SacredSaffron,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "${day.rainProbability}%",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = InfoTeal
                                            )
                                        }
                                        Text(
                                            text = "${day.maxTempC.roundToInt()}° / ${day.minTempC.roundToInt()}°",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = BrightGold
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Text(
                            text = AppStrings.weatherSourceNote.get(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftParchment,
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WeatherMetricTile(
    icon: ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = ObsidianCard,
        border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.2f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = BrightGold,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = SoftParchment
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleSmall,
                    color = WarmIvory
                )
            }
        }
    }
}
