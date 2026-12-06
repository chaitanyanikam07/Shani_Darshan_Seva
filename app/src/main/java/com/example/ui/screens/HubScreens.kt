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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.model.CrowdAssessment
import com.example.model.LocalizedText
import com.example.model.NotificationPreferences
import com.example.ui.components.SacredCard
import com.example.ui.components.SacredSubScreenHeader
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SacredSaffron
import com.example.ui.theme.SoftParchment
import com.example.ui.theme.TempleGold
import com.example.ui.theme.WarmIvory
import com.example.viewmodel.LiveClockState

@Composable
fun DarshanAndAartiHubScreen(
    initialTab: Int,
    language: AppLanguage,
    clockState: LiveClockState,
    crowdState: CrowdAssessment,
    notificationPrefs: NotificationPreferences,
    onRefreshCrowd: () -> Unit,
    onToggleMorning: (Boolean) -> Unit,
    onToggleMidday: (Boolean) -> Unit,
    onToggleEvening: (Boolean) -> Unit,
    onToggleSaturdayCrowd: (Boolean) -> Unit,
    onSendTestAlert: () -> Boolean,
    onSelectLanguage: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable(initialTab) { mutableIntStateOf(initialTab) }

    Column(modifier = modifier.fillMaxSize()) {
        SingleChoiceSegmentedButtonRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            SegmentedButton(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                colors = SegmentedButtonDefaults.colors(
                    activeContainerColor = TempleGold,
                    activeContentColor = ObsidianVoid,
                    inactiveContainerColor = ObsidianCard,
                    inactiveContentColor = SoftParchment
                ),
                modifier = Modifier.testTag("tab_darshan_crowd")
            ) {
                Text(AppStrings.quickDarshan.get(language))
            }
            SegmentedButton(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                colors = SegmentedButtonDefaults.colors(
                    activeContainerColor = TempleGold,
                    activeContentColor = ObsidianVoid,
                    inactiveContainerColor = ObsidianCard,
                    inactiveContentColor = SoftParchment
                ),
                modifier = Modifier.testTag("tab_aarti_timings")
            ) {
                Text(AppStrings.quickAarti.get(language))
            }
        }

        if (selectedTab == 0) {
            DarshanCrowdScreen(
                language = language,
                crowdState = crowdState,
                onRefreshCrowd = onRefreshCrowd,
                onSelectLanguage = onSelectLanguage,
                onNavigateToAarti = { selectedTab = 1 },
                onBack = null
            )
        } else {
            AartiScheduleScreen(
                language = language,
                clockState = clockState,
                notificationPrefs = notificationPrefs,
                onToggleMorning = onToggleMorning,
                onToggleMidday = onToggleMidday,
                onToggleEvening = onToggleEvening,
                onToggleSaturdayCrowd = onToggleSaturdayCrowd,
                onSendTestAlert = onSendTestAlert,
                onSelectLanguage = onSelectLanguage,
                onBack = null
            )
        }
    }
}

@Composable
fun StayAndFoodHubScreen(
    initialTab: Int,
    language: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable(initialTab) { mutableIntStateOf(initialTab) }

    Column(modifier = modifier.fillMaxSize()) {
        SacredSubScreenHeader(
            title = if (selectedTab == 0) AppStrings.hotelsTab.get(language) else AppStrings.foodTab.get(language),
            subtitle = AppStrings.templeSubtitle.get(language),
            language = language,
            onSelectLanguage = onSelectLanguage,
            onBack = null
        )

        SingleChoiceSegmentedButtonRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
        ) {
            SegmentedButton(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                colors = SegmentedButtonDefaults.colors(
                    activeContainerColor = TempleGold,
                    activeContentColor = ObsidianVoid,
                    inactiveContainerColor = ObsidianCard,
                    inactiveContentColor = SoftParchment
                ),
                modifier = Modifier.testTag("tab_hotels")
            ) {
                Text(AppStrings.hotelsTab.get(language))
            }
            SegmentedButton(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                colors = SegmentedButtonDefaults.colors(
                    activeContainerColor = SacredSaffron,
                    activeContentColor = ObsidianVoid,
                    inactiveContainerColor = ObsidianCard,
                    inactiveContentColor = SoftParchment
                ),
                modifier = Modifier.testTag("tab_food")
            ) {
                Text(AppStrings.foodTab.get(language))
            }
        }

        if (selectedTab == 0) {
            HotelsScreen(
                language = language,
                onSelectLanguage = onSelectLanguage,
                showHeader = false
            )
        } else {
            FoodBhojanalayScreen(
                language = language,
                onSelectLanguage = onSelectLanguage,
                showHeader = false
            )
        }
    }
}

@Composable
fun ExploreHubScreen(
    language: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    onOpenHistory: () -> Unit,
    onOpenWeather: () -> Unit,
    onOpenGallery: () -> Unit,
    onOpenGuide: () -> Unit,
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
                    title = AppStrings.navExplore.get(language),
                    subtitle = AppStrings.templeSubtitle.get(language),
                    language = language,
                    onSelectLanguage = onSelectLanguage,
                    onBack = null
                )
            }

            item {
                ExploreMenuCard(
                    icon = Icons.Default.AutoStories,
                    title = AppStrings.quickHistory.get(language),
                    subtitle = LocalizedText(
                        "Swayambhu Shila discovery, open-air shrine, doorless village tradition & Saturday worship",
                        "स्वयंभू शिळा कथा, उघडे मंदिर, दरवाजे नसलेले गाव व शनिवार उपासना",
                        "स्वयंभू शिला कथा, खुला मंदिर, बिना दरवाजों का गाँव और शनिवार उपासना"
                    ).get(language),
                    tag = "explore_history_card",
                    onClick = onOpenHistory
                )
            }

            item {
                ExploreMenuCard(
                    icon = Icons.Default.WbSunny,
                    title = AppStrings.currentWeather.get(language),
                    subtitle = LocalizedText(
                        "Live Open-Meteo temperature, rain alerts, sunrise/sunset, 24-hour & 7-day forecast",
                        "थेट तापमान, पावसाचा इशारा, सूर्योदय-सूर्यास्त व ७ दिवसांचा हवामान अंदाज",
                        "लाइव तापमान, बारिश अलर्ट, सूर्योदय-सूर्यास्त व 7 दिन का पूर्वानुमान"
                    ).get(language),
                    tag = "explore_weather_card",
                    onClick = onOpenWeather
                )
            }

            item {
                ExploreMenuCard(
                    icon = Icons.Default.PhotoLibrary,
                    title = AppStrings.quickGallery.get(language),
                    subtitle = LocalizedText(
                        "Curated temple courtyard, Lord Shani Shila, village, Bhojanalay & festival visuals",
                        "मंदिर प्रांगण, श्री शनी शिळा, गाव, भोजनालय व उत्सव छायाचित्रे",
                        "मंदिर प्रांगण, शनि शिला, गाँव, भोजनालय एवं उत्सव छायाचित्र"
                    ).get(language),
                    tag = "explore_gallery_card",
                    onClick = onOpenGallery
                )
            }

            item {
                ExploreMenuCard(
                    icon = Icons.Default.Info,
                    title = AppStrings.quickGuide.get(language),
                    subtitle = LocalizedText(
                        "How to reach, rail/bus stations, parking, dress guidelines, senior facilities & emergency contacts",
                        "कसे पोहोचावे, रेल्वे/बस स्थानके, पार्किंग, नियम, ज्येष्ठ नागरिक सुविधा व आपत्कालीन संपर्क",
                        "कैसे पहुँचें, रेल/बस स्टेशन, पार्किंग, नियम, वरिष्ठ नागरिक सुविधाएं एवं आपातकालीन संपर्क"
                    ).get(language),
                    tag = "explore_guide_card",
                    onClick = onOpenGuide
                )
            }
        }
    }
}

@Composable
private fun ExploreMenuCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    tag: String,
    onClick: () -> Unit
) {
    SacredCard(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .testTag(tag),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(TempleGold.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = BrightGold,
                    modifier = Modifier.size(26.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = WarmIvory
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftParchment
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = TempleGold
            )
        }
    }
}
