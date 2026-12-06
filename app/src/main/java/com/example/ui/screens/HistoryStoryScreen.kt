package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.data.TempleDataRepository
import com.example.model.AppLanguage
import com.example.model.FactClassification
import com.example.ui.components.SacredCard
import com.example.ui.components.SacredSubScreenHeader
import com.example.ui.theme.BrightGold
import com.example.ui.theme.InfoTeal
import com.example.ui.theme.ObsidianElevated
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SacredSaffron
import com.example.ui.theme.SoftParchment
import com.example.ui.theme.TempleGold
import com.example.ui.theme.WarmIvory

@Composable
fun HistoryStoryScreen(
    language: AppLanguage,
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                SacredSubScreenHeader(
                    title = AppStrings.quickHistory.get(language),
                    subtitle = AppStrings.templeName.get(language),
                    language = language,
                    onSelectLanguage = onSelectLanguage,
                    onBack = onBack
                )
            }

            // Legend clearly explaining Belief vs Documented Historical Context
            item {
                SacredCard(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    containerColor = ObsidianElevated,
                    borderColor = TempleGold.copy(alpha = 0.35f)
                ) {
                    Text(
                        text = when (language) {
                            AppLanguage.EN -> "Respectful Distinction: Each chapter below is clearly labeled to distinguish sacred religious beliefs & oral traditions from documented local history."
                            AppLanguage.MR -> "स्पष्ट नोंद: खालील प्रत्येक अध्यायात धार्मिक श्रद्धा व पारंपरिक कथा आणि नोंदवलेली ऐतिहासिक माहिती स्वतंत्रपणे दर्शवली आहे."
                            AppLanguage.HI -> "स्पष्ट सूचना: नीचे प्रत्येक अध्याय में धार्मिक आस्था व परंपरा और दस्तावेजी स्थानीय इतिहास को अलग-अलग चिह्नित किया गया है।"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftParchment
                    )
                }
            }

            items(TempleDataRepository.historyChapters, key = { it.id }) { chapter ->
                val isTradition = chapter.classification == FactClassification.RELIGIOUS_TRADITION
                val badgeAccent = if (isTradition) SacredSaffron else InfoTeal

                SacredCard(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    borderColor = badgeAccent.copy(alpha = 0.45f)
                ) {
                    // Chapter Badge + Classification Tag
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "0${chapter.number}",
                            style = MaterialTheme.typography.headlineMedium,
                            color = BrightGold
                        )
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = badgeAccent.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, badgeAccent.copy(alpha = 0.65f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (isTradition) Icons.Default.AutoAwesome else Icons.Default.Verified,
                                    contentDescription = null,
                                    tint = badgeAccent,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                Text(
                                    text = AppStrings.classificationLabel(chapter.classification, language),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = badgeAccent
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = chapter.title.get(language),
                        style = MaterialTheme.typography.headlineMedium,
                        color = WarmIvory
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = chapter.summary.get(language),
                        style = MaterialTheme.typography.titleSmall,
                        color = BrightGold
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(190.dp)
                            .clip(RoundedCornerShape(14.dp))
                    ) {
                        Image(
                            painter = painterResource(id = chapter.imageRes),
                            contentDescription = chapter.imageCaption.get(language),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Surface(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(8.dp),
                            shape = RoundedCornerShape(8.dp),
                            color = ObsidianVoid.copy(alpha = 0.78f)
                        ) {
                            Text(
                                text = chapter.imageCaption.get(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = WarmIvory,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = chapter.body.get(language),
                        style = MaterialTheme.typography.bodyLarge,
                        color = SoftParchment
                    )
                }
            }
        }
    }
}
