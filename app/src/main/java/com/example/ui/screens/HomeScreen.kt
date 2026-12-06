package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.model.CrowdAssessment
import com.example.model.WeatherUiState
import com.example.ui.components.CrowdBadge
import com.example.ui.components.LanguageSwitcherPill
import com.example.ui.components.SacredCard
import com.example.ui.components.SacredSectionTitle
import com.example.ui.components.weatherIconForCode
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
import kotlin.math.roundToInt

@Composable
fun HomeScreen(
    language: AppLanguage,
    clockState: LiveClockState,
    crowdState: CrowdAssessment,
    weatherState: WeatherUiState,
    onSelectLanguage: (AppLanguage) -> Unit,
    onNavigateToDarshan: () -> Unit,
    onNavigateToAarti: () -> Unit,
    onNavigateToHotels: () -> Unit,
    onNavigateToFood: () -> Unit,
    onNavigateToMap: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToWeather: () -> Unit,
    onNavigateToGallery: () -> Unit,
    onNavigateToGuide: () -> Unit,
    modifier: Modifier = Modifier
) {
    val heroSlides = listOf(
        R.drawable.img_shani_temple_hero_1796524068108 to AppStrings.templeName.get(language),
        R.drawable.img_shani_shila_sanctum_1796524068476 to AppStrings.invocation.get(language),
        R.drawable.img_shingnapur_village_1796524071984 to AppStrings.templeSubtitle.get(language)
    )
    val pagerState = rememberPagerState(pageCount = { heroSlides.size })

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Atmospheric Temple Hero Carousel
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(290.dp)
                ) {
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.fillMaxSize()
                    ) { page ->
                        Image(
                            painter = painterResource(id = heroSlides[page].first),
                            contentDescription = heroSlides[page].second,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }

                    // Rich obsidian-gold atmospheric gradient overlay
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colorStops = arrayOf(
                                        0.0f to ObsidianVoid.copy(alpha = 0.72f),
                                        0.4f to ObsidianVoid.copy(alpha = 0.22f),
                                        0.72f to ObsidianVoid.copy(alpha = 0.78f),
                                        1.0f to ObsidianVoid
                                    )
                                )
                            )
                    )

                    // Top bar with sacred invocation & language switcher
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = ObsidianVoid.copy(alpha = 0.72f),
                            border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.4f))
                        ) {
                            Text(
                                text = AppStrings.invocation.get(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = BrightGold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                        LanguageSwitcherPill(
                            currentLanguage = language,
                            onSelectLanguage = onSelectLanguage
                        )
                    }

                    // Bottom hero identity + pager indicator
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 14.dp)
                    ) {
                        Text(
                            text = AppStrings.templeName.get(language),
                            style = MaterialTheme.typography.displaySmall,
                            color = WarmIvory
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = SacredSaffron,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = AppStrings.templeSubtitle.get(language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = SoftParchment
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            repeat(heroSlides.size) { idx ->
                                val active = pagerState.currentPage == idx
                                Box(
                                    modifier = Modifier
                                        .height(6.dp)
                                        .width(if (active) 22.dp else 6.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (active) TempleGold else SoftParchment.copy(alpha = 0.45f)
                                        )
                                )
                            }
                        }
                    }
                }
            }

            // 2. Live Temple Clock (IST) + Weather + Crowd Summary Cards
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Live Date & Time Strip
                    SacredCard(
                        borderColor = TempleGold.copy(alpha = 0.35f)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(TempleGold.copy(alpha = 0.14f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AccessTime,
                                        contentDescription = null,
                                        tint = BrightGold
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = AppStrings.liveDateTimeIst.get(language),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SoftParchment
                                    )
                                    Text(
                                        text = clockState.dateFormatted,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = WarmIvory
                                    )
                                }
                            }
                            Text(
                                text = clockState.timeFormatted,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = BrightGold
                            )
                        }
                    }

                    // Weather & Crowd Dual Cards
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Live Weather Card
                        SacredCard(
                            modifier = Modifier
                                .weight(1f)
                                .testTag("home_weather_card"),
                            onClick = onNavigateToWeather
                        ) {
                            Text(
                                text = AppStrings.currentWeather.get(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = SoftParchment,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            when (weatherState) {
                                is WeatherUiState.Loading -> {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(18.dp),
                                            strokeWidth = 2.dp,
                                            color = TempleGold
                                        )
                                        Text(
                                            text = "PIN 414105...",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = SoftParchment
                                        )
                                    }
                                }
                                is WeatherUiState.Success -> {
                                    val w = weatherState.data
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = weatherIconForCode(w.weatherCode),
                                            contentDescription = null,
                                            tint = SacredSaffron,
                                            modifier = Modifier.size(26.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "${w.temperatureC.roundToInt()}°C",
                                            style = MaterialTheme.typography.headlineMedium,
                                            color = WarmIvory
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = AppStrings.weatherConditionText(w.weatherCode, language),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = BrightGold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                is WeatherUiState.Error -> {
                                    Text(
                                        text = AppStrings.retry.get(language),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = SacredSaffron
                                    )
                                    Text(
                                        text = "PIN 414105",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SoftParchment
                                    )
                                }
                            }
                        }

                        // Current Crowd Status Card
                        SacredCard(
                            modifier = Modifier
                                .weight(1f)
                                .testTag("home_crowd_card"),
                            onClick = onNavigateToDarshan
                        ) {
                            Text(
                                text = AppStrings.crowdStatusTitle.get(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = SoftParchment,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            CrowdBadge(level = crowdState.level, language = language)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = crowdState.estimatedWait.get(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = WarmIvory,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // 3. Next Aarti Countdown Banner
            item {
                Surface(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { onNavigateToAarti() }
                        .testTag("home_next_aarti_card"),
                    shape = RoundedCornerShape(20.dp),
                    color = SaffronContainer,
                    border = BorderStroke(1.dp, SacredSaffron.copy(alpha = 0.65f))
                ) {
                    Row(
                        modifier = Modifier
                            .background(
                                Brush.horizontalGradient(
                                    listOf(
                                        SaffronContainer,
                                        ObsidianCard
                                    )
                                )
                            )
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(CircleShape)
                                    .background(SacredSaffron.copy(alpha = 0.22f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = SaffronGlow,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = AppStrings.nextAarti.get(language),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SaffronGlow
                                )
                                Text(
                                    text = clockState.nextAarti.name.get(language),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = WarmIvory,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = clockState.nextAarti.displayTime + " IST",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = BrightGold
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = ObsidianVoid.copy(alpha = 0.78f),
                            border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.45f))
                        ) {
                            Text(
                                text = clockState.countdownText,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = BrightGold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }

            // 4. Primary 6 Quick Buttons (Darshan, Aarti, Hotels, Food, Map, History)
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SacredSectionTitle(title = AppStrings.quickAccess.get(language))

                    val quickActions = listOf(
                        QuickActionSpec(
                            tag = "quick_btn_darshan",
                            title = AppStrings.quickDarshan.get(language),
                            icon = Icons.Default.Groups,
                            accent = SacredSaffron,
                            onClick = onNavigateToDarshan
                        ),
                        QuickActionSpec(
                            tag = "quick_btn_aarti",
                            title = AppStrings.quickAarti.get(language),
                            icon = Icons.Default.LocalFireDepartment,
                            accent = BrightGold,
                            onClick = onNavigateToAarti
                        ),
                        QuickActionSpec(
                            tag = "quick_btn_hotels",
                            title = AppStrings.quickHotels.get(language),
                            icon = Icons.Default.Hotel,
                            accent = TempleGold,
                            onClick = onNavigateToHotels
                        ),
                        QuickActionSpec(
                            tag = "quick_btn_food",
                            title = AppStrings.quickFood.get(language),
                            icon = Icons.Default.Restaurant,
                            accent = SacredSaffron,
                            onClick = onNavigateToFood
                        ),
                        QuickActionSpec(
                            tag = "quick_btn_map",
                            title = AppStrings.quickMap.get(language),
                            icon = Icons.Default.Map,
                            accent = BrightGold,
                            onClick = onNavigateToMap
                        ),
                        QuickActionSpec(
                            tag = "quick_btn_history",
                            title = AppStrings.quickHistory.get(language),
                            icon = Icons.Default.AutoStories,
                            accent = TempleGold,
                            onClick = onNavigateToHistory
                        )
                    )

                    quickActions.chunked(2).forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            rowItems.forEach { item ->
                                QuickActionTile(
                                    spec = item,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // 5. Secondary Essential Modules (Weather 414105, Photo Gallery, Devotee Guide)
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CompactGuideChip(
                            title = AppStrings.quickWeather.get(language),
                            icon = Icons.Default.WbSunny,
                            tag = "quick_btn_weather",
                            onClick = onNavigateToWeather,
                            modifier = Modifier.weight(1f)
                        )
                        CompactGuideChip(
                            title = AppStrings.quickGallery.get(language),
                            icon = Icons.Default.PhotoLibrary,
                            tag = "quick_btn_gallery",
                            onClick = onNavigateToGallery,
                            modifier = Modifier.weight(1f)
                        )
                        CompactGuideChip(
                            title = AppStrings.quickGuide.get(language),
                            icon = Icons.Default.Info,
                            tag = "quick_btn_guide",
                            onClick = onNavigateToGuide,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

private data class QuickActionSpec(
    val tag: String,
    val title: String,
    val icon: ImageVector,
    val accent: Color,
    val onClick: () -> Unit
)

@Composable
private fun QuickActionTile(
    spec: QuickActionSpec,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = spec.onClick,
        modifier = modifier
            .height(82.dp)
            .testTag(spec.tag),
        shape = RoundedCornerShape(18.dp),
        color = ObsidianCard,
        border = BorderStroke(1.dp, spec.accent.copy(alpha = 0.28f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(spec.accent.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = spec.icon,
                    contentDescription = spec.title,
                    tint = spec.accent,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = spec.title,
                style = MaterialTheme.typography.titleSmall,
                color = WarmIvory,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun CompactGuideChip(
    title: String,
    icon: ImageVector,
    tag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier
            .height(74.dp)
            .testTag(tag),
        shape = RoundedCornerShape(16.dp),
        color = ObsidianElevated,
        border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.22f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = BrightGold,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = WarmIvory,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
