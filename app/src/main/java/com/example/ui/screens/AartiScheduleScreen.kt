package com.example.ui.screens

import android.Manifest
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.data.TempleDataRepository
import com.example.model.AppLanguage
import com.example.model.NotificationPreferences
import com.example.ui.components.SacredCard
import com.example.ui.components.SacredSectionTitle
import com.example.ui.components.SacredSubScreenHeader
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianElevated
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SacredSaffron
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronGlow
import com.example.ui.theme.SoftParchment
import com.example.ui.theme.TempleGold
import com.example.ui.theme.WarmIvory
import com.example.viewmodel.LiveClockState

@Composable
fun AartiScheduleScreen(
    language: AppLanguage,
    clockState: LiveClockState,
    notificationPrefs: NotificationPreferences,
    onToggleMorning: (Boolean) -> Unit,
    onToggleMidday: (Boolean) -> Unit,
    onToggleEvening: (Boolean) -> Unit,
    onToggleSaturdayCrowd: (Boolean) -> Unit,
    onSendTestAlert: () -> Boolean,
    onSelectLanguage: (AppLanguage) -> Unit,
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var pendingAction by remember { mutableStateOf<(() -> Unit)?>(null) }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            pendingAction?.invoke()
        } else {
            Toast.makeText(
                context,
                "Enable notification permission in Android settings to receive Aarti alerts.",
                Toast.LENGTH_LONG
            ).show()
        }
        pendingAction = null
    }

    fun runWithNotificationPermission(action: () -> Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            pendingAction = action
            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            action()
        }
    }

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
                    title = AppStrings.aartiTimingsTitle.get(language),
                    subtitle = "${clockState.dateFormatted} • ${clockState.timeFormatted} IST",
                    language = language,
                    onSelectLanguage = onSelectLanguage,
                    onBack = onBack
                )
            }

            // Live Next Aarti Countdown Hero
            item {
                Surface(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(1.dp, SacredSaffron.copy(alpha = 0.7f)),
                    color = SaffronContainer
                ) {
                    Column(
                        modifier = Modifier
                            .background(
                                Brush.verticalGradient(listOf(SaffronContainer, ObsidianCard))
                            )
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .clip(CircleShape)
                                .background(SacredSaffron.copy(alpha = 0.22f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalFireDepartment,
                                contentDescription = null,
                                tint = SaffronGlow,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = AppStrings.nextAarti.get(language),
                            style = MaterialTheme.typography.labelLarge,
                            color = SaffronGlow
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = clockState.nextAarti.name.get(language),
                            style = MaterialTheme.typography.headlineMedium,
                            color = WarmIvory
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = ObsidianVoid.copy(alpha = 0.8f),
                            border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.5f))
                        ) {
                            Text(
                                text = clockState.countdownText,
                                style = MaterialTheme.typography.displaySmall,
                                color = BrightGold,
                                modifier = Modifier.padding(horizontal = 22.dp, vertical = 10.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${clockState.nextAarti.displayTime} IST",
                            style = MaterialTheme.typography.titleMedium,
                            color = SoftParchment
                        )
                    }
                }
            }

            // Prominent 3 Daily Aarti Timings
            item {
                SacredSectionTitle(
                    title = AppStrings.aartiTimingsTitle.get(language),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            items(TempleDataRepository.dailyAartiSchedule, key = { it.id }) { aarti ->
                val isNext = aarti.id == clockState.nextAarti.id
                SacredCard(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    borderColor = if (isNext) SacredSaffron.copy(alpha = 0.7f) else TempleGold.copy(alpha = 0.25f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = aarti.name.get(language),
                                style = MaterialTheme.typography.titleMedium,
                                color = WarmIvory
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = aarti.description.get(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = SoftParchment
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isNext) SacredSaffron else ObsidianElevated
                        ) {
                            Text(
                                text = aarti.displayTime,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isNext) ObsidianVoid else BrightGold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }

            // Notifications Before Aarti & Saturday Crowd Alert
            item {
                SacredCard(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    borderColor = TempleGold.copy(alpha = 0.35f)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.NotificationsActive,
                            contentDescription = null,
                            tint = BrightGold
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = AppStrings.aartiAlertsTitle.get(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = WarmIvory
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))

                    AlertToggleRow(
                        title = "Morning Aarti (3:45 AM alert)",
                        checked = notificationPrefs.morningAartiEnabled,
                        tag = "toggle_morning_aarti",
                        onCheckedChange = { enable ->
                            if (enable) runWithNotificationPermission { onToggleMorning(true) }
                            else onToggleMorning(false)
                        }
                    )
                    AlertToggleRow(
                        title = "Midday Aarti (11:40 AM alert)",
                        checked = notificationPrefs.middayAartiEnabled,
                        tag = "toggle_midday_aarti",
                        onCheckedChange = { enable ->
                            if (enable) runWithNotificationPermission { onToggleMidday(true) }
                            else onToggleMidday(false)
                        }
                    )
                    AlertToggleRow(
                        title = "Evening Aarti (5:45 PM alert)",
                        checked = notificationPrefs.eveningAartiEnabled,
                        tag = "toggle_evening_aarti",
                        onCheckedChange = { enable ->
                            if (enable) runWithNotificationPermission { onToggleEvening(true) }
                            else onToggleEvening(false)
                        }
                    )
                    AlertToggleRow(
                        title = "Saturday Crowd Alert (Fri 8:00 PM)",
                        checked = notificationPrefs.saturdayCrowdAlertEnabled,
                        tag = "toggle_saturday_alert",
                        onCheckedChange = { enable ->
                            if (enable) runWithNotificationPermission { onToggleSaturdayCrowd(true) }
                            else onToggleSaturdayCrowd(false)
                        }
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = {
                            runWithNotificationPermission {
                                val sent = onSendTestAlert()
                                if (sent) {
                                    Toast.makeText(
                                        context,
                                        "Aarti alert notification sent!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("send_test_alert_btn"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = TempleGold,
                            contentColor = ObsidianVoid
                        )
                    ) {
                        Text(text = AppStrings.testNotificationBtn.get(language))
                    }
                }
            }

            // Saturday Special Info
            item {
                SacredCard(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    containerColor = SaffronContainer.copy(alpha = 0.65f),
                    borderColor = SacredSaffron.copy(alpha = 0.5f)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Schedule,
                            contentDescription = null,
                            tint = SaffronGlow
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = AppStrings.saturdaySpecialTitle.get(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = WarmIvory
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = AppStrings.saturdayAlertBody.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftParchment
                    )
                }
            }

            // Festivals & Special Occasions
            item {
                SacredSectionTitle(
                    title = AppStrings.festivalSchedulesTitle.get(language),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            items(TempleDataRepository.festivals, key = { it.id }) { fest ->
                SacredCard(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Celebration,
                            contentDescription = null,
                            tint = BrightGold,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = fest.title.get(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = BrightGold
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = fest.timingNote.get(language),
                        style = MaterialTheme.typography.labelMedium,
                        color = SacredSaffron
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = fest.details.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftParchment
                    )
                }
            }

            // Mandatory Verification Disclaimer
            item {
                SacredCard(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    containerColor = ObsidianElevated,
                    borderColor = TempleGold.copy(alpha = 0.4f)
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = BrightGold,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = AppStrings.aartiDisclaimer.get(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = WarmIvory
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AlertToggleRow(
    title: String,
    checked: Boolean,
    tag: String,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            color = WarmIvory,
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(tag),
            colors = SwitchDefaults.colors(
                checkedThumbColor = ObsidianVoid,
                checkedTrackColor = TempleGold
            )
        )
    }
}
