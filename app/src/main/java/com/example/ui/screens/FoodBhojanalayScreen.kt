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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.example.model.FoodPlaceItem
import com.example.ui.components.SacredCard
import com.example.ui.components.SacredSubScreenHeader
import com.example.ui.theme.BrightGold
import com.example.ui.theme.CrowdLowGreen
import com.example.ui.theme.ObsidianElevated
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SacredSaffron
import com.example.ui.theme.SoftParchment
import com.example.ui.theme.TempleGold
import com.example.ui.theme.WarmIvory
import com.example.util.ExternalIntents

@Composable
fun FoodBhojanalayScreen(
    language: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    onBack: (() -> Unit)? = null,
    showHeader: Boolean = true,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val mealFilters = listOf("All", "Breakfast", "Lunch", "Dinner")
    var selectedFilter by remember { mutableStateOf("All") }

    val filteredFood = remember(selectedFilter) {
        TempleDataRepository.foodPlaces.filter { item ->
            selectedFilter == "All" ||
                item.mealAvailability.any { it.en.contains(selectedFilter, ignoreCase = true) }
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
            if (showHeader) {
                item {
                    SacredSubScreenHeader(
                        title = AppStrings.foodTab.get(language),
                        subtitle = AppStrings.templeSubtitle.get(language),
                        language = language,
                        onSelectLanguage = onSelectLanguage,
                        onBack = onBack
                    )
                }
            }

            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(mealFilters) { filter ->
                        val selected = selectedFilter == filter
                        FilterChip(
                            selected = selected,
                            onClick = { selectedFilter = filter },
                            label = { Text(filter) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = SacredSaffron,
                                selectedLabelColor = ObsidianVoid,
                                containerColor = ObsidianElevated,
                                labelColor = SoftParchment
                            ),
                            modifier = Modifier.testTag("food_filter_${filter.lowercase()}")
                        )
                    }
                }
            }

            items(filteredFood, key = { it.id }) { place ->
                FoodDetailCard(
                    place = place,
                    language = language,
                    onWalk = {
                        ExternalIntents.openGoogleMapsNavigation(
                            context,
                            place.latitude,
                            place.longitude,
                            place.name.get(language),
                            walking = true
                        )
                    },
                    onDrive = {
                        ExternalIntents.openGoogleMapsNavigation(
                            context,
                            place.latitude,
                            place.longitude,
                            place.name.get(language),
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
private fun FoodDetailCard(
    place: FoodPlaceItem,
    language: AppLanguage,
    onWalk: () -> Unit,
    onDrive: () -> Unit
) {
    SacredCard(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .testTag("food_card_${place.id}"),
        borderColor = if (place.isFeatured) SacredSaffron.copy(alpha = 0.65f) else TempleGold.copy(alpha = 0.25f)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(175.dp)
                .clip(RoundedCornerShape(14.dp))
        ) {
            Image(
                painter = painterResource(id = place.imageRes),
                contentDescription = place.name.get(language),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Row(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (place.isPureVeg) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = CrowdLowGreen
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Eco,
                                contentDescription = null,
                                tint = ObsidianVoid,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = AppStrings.pureVegBadge.get(language),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = ObsidianVoid
                            )
                        }
                    }
                }
                if (place.isMaharashtrian) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = ObsidianVoid.copy(alpha = 0.85f),
                        border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = AppStrings.maharashtrianBadge.get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = BrightGold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Surface(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(10.dp),
                shape = RoundedCornerShape(50),
                color = ObsidianVoid.copy(alpha = 0.85f)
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
                        text = "${ExternalIntents.formatMeters(place.distanceMeters)} ${AppStrings.fromTemple.get(language)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = WarmIvory
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = place.name.get(language),
            style = MaterialTheme.typography.titleLarge,
            color = WarmIvory
        )
        Text(
            text = place.category.get(language),
            style = MaterialTheme.typography.labelMedium,
            color = BrightGold
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = place.description.get(language),
            style = MaterialTheme.typography.bodyMedium,
            color = SoftParchment
        )

        Spacer(modifier = Modifier.height(10.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            place.specialties.forEach { spec ->
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = ObsidianElevated,
                    border = BorderStroke(1.dp, SacredSaffron.copy(alpha = 0.3f))
                ) {
                    Text(
                        text = spec.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = WarmIvory,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Schedule,
                contentDescription = null,
                tint = TempleGold,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = place.timings.get(language),
                style = MaterialTheme.typography.bodySmall,
                color = WarmIvory
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = place.priceGuidance.get(language),
            style = MaterialTheme.typography.titleSmall,
            color = SacredSaffron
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
                    .testTag("food_walk_${place.id}"),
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
                    .testTag("food_drive_${place.id}"),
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
