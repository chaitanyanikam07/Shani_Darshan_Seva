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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.data.TempleDataRepository
import com.example.model.AppLanguage
import com.example.model.CrowdAssessment
import com.example.model.CrowdLevel
import com.example.ui.components.CrowdBadge
import com.example.ui.components.SacredCard
import com.example.ui.components.SacredSectionTitle
import com.example.ui.components.SacredSubScreenHeader
import com.example.ui.components.crowdLevelColor
import com.example.ui.theme.BrightGold
import com.example.ui.theme.CrowdHighOrange
import com.example.ui.theme.CrowdLowGreen
import com.example.ui.theme.CrowdMediumYellow
import com.example.ui.theme.CrowdVeryHighRed
import com.example.ui.theme.ObsidianElevated
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SacredSaffron
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SoftParchment
import com.example.ui.theme.TempleGold
import com.example.ui.theme.WarmIvory
import com.example.util.ExternalIntents

@Composable
fun DarshanCrowdScreen(
    language: AppLanguage,
    crowdState: CrowdAssessment,
    onRefreshCrowd: () -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    onNavigateToAarti: () -> Unit,
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val accentColor = crowdLevelColor(crowdState.level)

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
                    title = AppStrings.quickDarshan.get(language),
                    subtitle = AppStrings.templeSubtitle.get(language),
                    language = language,
                    onSelectLanguage = onSelectLanguage,
                    onBack = onBack
                )
            }

            // Primary Current Crowd Card
            item {
                SacredCard(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    borderColor = accentColor.copy(alpha = 0.65f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CrowdBadge(level = crowdState.level, language = language)
                        IconButton(
                            onClick = onRefreshCrowd,
                            modifier = Modifier.testTag("refresh_crowd_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = AppStrings.refresh.get(language),
                                tint = TempleGold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = crowdState.summary.get(language),
                        style = MaterialTheme.typography.bodyLarge,
                        color = WarmIvory
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    // Estimated Wait Time Pill
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = ObsidianElevated,
                        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.3f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Schedule,
                                contentDescription = null,
                                tint = accentColor,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = AppStrings.estimatedWaitLabel.get(language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SoftParchment
                                )
                                Text(
                                    text = crowdState.estimatedWait.get(language),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = WarmIvory
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "${AppStrings.lastUpdatedLabel.get(language)}: ${crowdState.lastCheckedIst}",
                        style = MaterialTheme.typography.bodySmall,
                        color = BrightGold
                    )
                }
            }

            // Honest Live Data Transparency Banner
            item {
                SacredCard(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    containerColor = ObsidianElevated,
                    borderColor = TempleGold.copy(alpha = 0.25f)
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = TempleGold,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = AppStrings.crowdLiveUnavailableNote.get(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftParchment
                        )
                    }
                }
            }

            // Saturday High-Crowd Special Alert
            item {
                SacredCard(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    containerColor = SaffronContainer,
                    borderColor = CrowdVeryHighRed.copy(alpha = 0.7f)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.WarningAmber,
                            contentDescription = null,
                            tint = SacredSaffron,
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = AppStrings.saturdayAlertTitle.get(language),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = WarmIvory
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = AppStrings.saturdayAlertBody.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftParchment
                    )
                }
            }

            // Color-Coded Crowd Level Legend (Low/Medium/High/Very High)
            item {
                SacredCard(modifier = Modifier.padding(horizontal = 16.dp)) {
                    SacredSectionTitle(title = AppStrings.crowdStatusTitle.get(language))
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        CrowdLegendRow(CrowdLevel.LOW, "15–30 min", language)
                        CrowdLegendRow(CrowdLevel.MEDIUM, "40–75 min", language)
                        CrowdLegendRow(CrowdLevel.HIGH, "1.5–2.5 hrs", language)
                        CrowdLegendRow(CrowdLevel.VERY_HIGH, "2.5–4+ hrs (Saturday / Amavasya)", language)
                    }
                }
            }

            // Weekly Typical Crowd Bar Chart (Saturday Highlighted)
            item {
                SacredCard(modifier = Modifier.padding(horizontal = 16.dp)) {
                    SacredSectionTitle(title = AppStrings.weeklyCrowdPattern.get(language))
                    Spacer(modifier = Modifier.height(14.dp))
                    val weeklyPattern = listOf(
                        Triple("Mon", 0.30f, CrowdLowGreen),
                        Triple("Tue", 0.28f, CrowdLowGreen),
                        Triple("Wed", 0.30f, CrowdLowGreen),
                        Triple("Thu", 0.35f, CrowdLowGreen),
                        Triple("Fri", 0.50f, CrowdMediumYellow),
                        Triple("Sat", 1.00f, CrowdVeryHighRed),
                        Triple("Sun", 0.68f, CrowdHighOrange)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        weeklyPattern.forEach { (day, ratio, barColor) ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Bottom,
                                modifier = Modifier.weight(1f)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(24.dp)
                                        .height((95 * ratio).dp)
                                        .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                        .background(barColor)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = day,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = if (day == "Sat") FontWeight.Bold else FontWeight.Medium,
                                    color = if (day == "Sat") CrowdVeryHighRed else SoftParchment
                                )
                            }
                        }
                    }
                }
            }

            // Best Time to Visit + Action Buttons
            item {
                SacredCard(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AccessTime,
                            contentDescription = null,
                            tint = BrightGold
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = AppStrings.bestTimeLabel.get(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = BrightGold
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = crowdState.bestTimeRecommendation.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarmIvory
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onNavigateToAarti,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("darshan_to_aarti_btn"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = TempleGold,
                                contentColor = ObsidianVoid
                            )
                        ) {
                            Text(text = AppStrings.quickAarti.get(language))
                        }
                        OutlinedButton(
                            onClick = {
                                ExternalIntents.openWebsite(
                                    context,
                                    TempleDataRepository.OFFICIAL_DEVASTHAN_URL
                                )
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("darshan_official_site_btn"),
                            border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.55f))
                        ) {
                            Icon(
                                imageVector = Icons.Default.OpenInNew,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                                tint = BrightGold
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Devasthan",
                                color = BrightGold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CrowdLegendRow(
    level: CrowdLevel,
    typicalRange: String,
    language: AppLanguage
) {
    val color = crowdLevelColor(level)
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .clip(CircleShape)
                    .background(color)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = AppStrings.crowdLevelLabel(level, language),
                style = MaterialTheme.typography.titleSmall,
                color = WarmIvory
            )
        }
        Text(
            text = typicalRange,
            style = MaterialTheme.typography.bodySmall,
            color = SoftParchment
        )
    }
}
