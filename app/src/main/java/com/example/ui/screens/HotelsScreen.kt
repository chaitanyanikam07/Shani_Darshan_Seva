package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.data.TempleDataRepository
import com.example.model.AppLanguage
import com.example.model.HotelItem
import com.example.ui.components.SacredCard
import com.example.ui.components.SacredSubScreenHeader
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ObsidianElevated
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SacredSaffron
import com.example.ui.theme.SoftParchment
import com.example.ui.theme.TempleGold
import com.example.ui.theme.WarmIvory
import com.example.util.ExternalIntents

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HotelsScreen(
    language: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    onBack: (() -> Unit)? = null,
    showHeader: Boolean = true,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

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
            if (showHeader) {
                item {
                    SacredSubScreenHeader(
                        title = AppStrings.hotelsTab.get(language),
                        subtitle = AppStrings.templeSubtitle.get(language),
                        language = language,
                        onSelectLanguage = onSelectLanguage,
                        onBack = onBack
                    )
                }
            }

            item {
                SacredCard(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    containerColor = ObsidianElevated,
                    borderColor = TempleGold.copy(alpha = 0.28f)
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = BrightGold,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = AppStrings.pricingDisclaimer.get(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftParchment
                        )
                    }
                }
            }

            items(TempleDataRepository.hotels, key = { it.id }) { hotel ->
                HotelDetailCard(
                    hotel = hotel,
                    language = language,
                    onWalk = {
                        ExternalIntents.openGoogleMapsNavigation(
                            context,
                            hotel.latitude,
                            hotel.longitude,
                            hotel.name.get(language),
                            walking = true
                        )
                    },
                    onDrive = {
                        ExternalIntents.openGoogleMapsNavigation(
                            context,
                            hotel.latitude,
                            hotel.longitude,
                            hotel.name.get(language),
                            walking = false
                        )
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HotelDetailCard(
    hotel: HotelItem,
    language: AppLanguage,
    onWalk: () -> Unit,
    onDrive: () -> Unit
) {
    SacredCard(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .testTag("hotel_card_${hotel.id}"),
        borderColor = if (hotel.isFeatured) SacredSaffron.copy(alpha = 0.65f) else TempleGold.copy(alpha = 0.25f)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(175.dp)
                .clip(RoundedCornerShape(14.dp))
        ) {
            Image(
                painter = painterResource(id = hotel.imageRes),
                contentDescription = hotel.name.get(language),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            if (hotel.isFeatured) {
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp),
                    shape = RoundedCornerShape(50),
                    color = SacredSaffron
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = ObsidianVoid,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Featured Stay",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = ObsidianVoid
                        )
                    }
                }
            }
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(10.dp),
                shape = RoundedCornerShape(50),
                color = ObsidianVoid.copy(alpha = 0.85f),
                border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = BrightGold,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${ExternalIntents.formatMeters(hotel.distanceMeters)} ${AppStrings.fromTemple.get(language)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = WarmIvory
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = hotel.name.get(language),
            style = MaterialTheme.typography.titleLarge,
            color = WarmIvory
        )
        Text(
            text = hotel.category.get(language),
            style = MaterialTheme.typography.labelMedium,
            color = BrightGold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = hotel.description.get(language),
            style = MaterialTheme.typography.bodyMedium,
            color = SoftParchment
        )
        Spacer(modifier = Modifier.height(10.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            hotel.amenities.forEach { amenity ->
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = ObsidianElevated,
                    border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.2f))
                ) {
                    Text(
                        text = amenity.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = WarmIvory,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = hotel.priceGuidance.get(language),
            style = MaterialTheme.typography.titleSmall,
            color = SacredSaffron
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = hotel.contactNote.get(language),
            style = MaterialTheme.typography.bodySmall,
            color = SoftParchment
        )

        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = onWalk,
                modifier = Modifier
                    .weight(1f)
                    .testTag("hotel_walk_${hotel.id}"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TempleGold,
                    contentColor = ObsidianVoid
                )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.DirectionsWalk,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(AppStrings.walkingDirections.get(language))
            }
            OutlinedButton(
                onClick = onDrive,
                modifier = Modifier
                    .weight(1f)
                    .testTag("hotel_drive_${hotel.id}"),
                border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.55f))
            ) {
                Icon(
                    imageVector = Icons.Default.DirectionsCar,
                    contentDescription = null,
                    tint = BrightGold,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(AppStrings.drivingDirections.get(language), color = BrightGold)
            }
        }
    }
}
