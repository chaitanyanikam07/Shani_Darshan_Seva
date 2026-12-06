package com.example.ui.screens

import android.Manifest
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocalParking
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TempleHindu
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.data.AppStrings
import com.example.data.TempleDataRepository
import com.example.model.AppLanguage
import com.example.model.MapCategory
import com.example.model.MapPinItem
import com.example.model.UserLocationState
import com.example.ui.components.SacredSubScreenHeader
import com.example.ui.theme.AlertCrimson
import com.example.ui.theme.BrightGold
import com.example.ui.theme.CrowdLowGreen
import com.example.ui.theme.InfoTeal
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianElevated
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SacredSaffron
import com.example.ui.theme.SkyIndigo
import com.example.ui.theme.SoftParchment
import com.example.ui.theme.TempleGold
import com.example.ui.theme.WarmIvory
import com.example.util.ExternalIntents
import java.util.Locale
import kotlin.math.PI
import kotlin.math.atan
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.ln
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sinh
import kotlin.math.tan

@Composable
fun InteractiveMapScreen(
    language: AppLanguage,
    userLocation: UserLocationState?,
    locationStatusMessage: String?,
    onRequestLocation: () -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(MapCategory.ALL) }
    var selectedPin by remember { mutableStateOf<MapPinItem?>(TempleDataRepository.mapPins.first()) }

    var zoomLevel by remember { mutableIntStateOf(16) }
    var centerLat by remember { mutableDoubleStateOf(TempleDataRepository.TEMPLE_LAT) }
    var centerLon by remember { mutableDoubleStateOf(TempleDataRepository.TEMPLE_LON) }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        val granted = result[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            result[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (granted) {
            onRequestLocation()
        } else {
            Toast.makeText(
                context,
                "Location permission is needed to compute live distance from you.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    val filteredPins = remember(searchQuery, selectedCategory, language) {
        TempleDataRepository.mapPins.filter { pin ->
            val catOk = selectedCategory == MapCategory.ALL || pin.category == selectedCategory
            val q = searchQuery.trim().lowercase()
            val queryOk = q.isEmpty() ||
                pin.name.en.lowercase().contains(q) ||
                pin.name.mr.lowercase().contains(q) ||
                pin.name.hi.lowercase().contains(q) ||
                pin.details.get(language).lowercase().contains(q)
            catOk && queryOk
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        SacredSubScreenHeader(
            title = AppStrings.quickMap.get(language),
            subtitle = AppStrings.templeSubtitle.get(language),
            language = language,
            onSelectLanguage = onSelectLanguage,
            onBack = onBack
        )

        // Search Nearby Places Input
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    text = AppStrings.searchPlacesHint.get(language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftParchment
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = TempleGold
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Clear search",
                            tint = SoftParchment
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = TempleGold,
                unfocusedBorderColor = TempleGold.copy(alpha = 0.28f),
                focusedContainerColor = ObsidianCard,
                unfocusedContainerColor = ObsidianCard,
                focusedTextColor = WarmIvory,
                unfocusedTextColor = WarmIvory
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .testTag("map_search_input")
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Category Filter Chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(MapCategory.entries) { cat ->
                val isSelected = selectedCategory == cat
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        selectedCategory = cat
                        val match = TempleDataRepository.mapPins.firstOrNull {
                            cat == MapCategory.ALL || it.category == cat
                        }
                        if (match != null) {
                            selectedPin = match
                            centerLat = match.latitude
                            centerLon = match.longitude
                        }
                    },
                    label = {
                        Text(
                            text = AppStrings.mapCategoryLabel(cat, language),
                            style = MaterialTheme.typography.labelMedium
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = TempleGold,
                        selectedLabelColor = ObsidianVoid,
                        containerColor = ObsidianCard,
                        labelColor = SoftParchment
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = isSelected,
                        borderColor = TempleGold.copy(alpha = 0.25f)
                    ),
                    modifier = Modifier.testTag("map_cat_${cat.name.lowercase()}")
                )
            }
        }

        // User GPS Distance Ribbon (when active)
        if (userLocation != null) {
            Surface(
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = ObsidianElevated,
                border = BorderStroke(1.dp, CrowdLowGreen.copy(alpha = 0.45f))
            ) {
                Text(
                    text = String.format(
                        Locale.ENGLISH,
                        "GPS Active • %.1f km %s (Shri Shani Shingnapur)",
                        userLocation.distanceToTempleKm,
                        AppStrings.awayFromYou.get(language)
                    ),
                    style = MaterialTheme.typography.labelMedium,
                    color = CrowdLowGreen,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        } else if (!locationStatusMessage.isNullOrBlank()) {
            Text(
                text = locationStatusMessage,
                style = MaterialTheme.typography.labelSmall,
                color = SacredSaffron,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Interactive Georeferenced Tile Map Canvas
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(SkyIndigo)
                .clipToBounds()
        ) {
            val density = LocalDensity.current
            val widthPx = with(density) { maxWidth.toPx() }
            val heightPx = with(density) { maxHeight.toPx() }
            val tileSizePx = 256f * density.density * 0.9f

            val centerWorldX = lonToTileX(centerLon, zoomLevel) * tileSizePx
            val centerWorldY = latToTileY(centerLat, zoomLevel) * tileSizePx

            // Pan gesture layer + Offline topographic grid backdrop
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(zoomLevel, tileSizePx) {
                        detectDragGestures { change, dragAmount ->
                            change.consume()
                            val newTileX = lonToTileX(centerLon, zoomLevel) - (dragAmount.x / tileSizePx)
                            val newTileY = latToTileY(centerLat, zoomLevel) - (dragAmount.y / tileSizePx)
                            centerLon = tileXToLon(newTileX, zoomLevel).coerceIn(74.75, 74.92)
                            centerLat = tileYToLat(newTileY, zoomLevel).coerceIn(19.32, 19.45)
                        }
                    }
            ) {
                // Stylized topographic dark fallback grid
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val step = 64f
                    var x = 0f
                    while (x < size.width) {
                        drawLine(
                            color = TempleGold.copy(alpha = 0.08f),
                            start = Offset(x, 0f),
                            end = Offset(x, size.height),
                            strokeWidth = 1f
                        )
                        x += step
                    }
                    var y = 0f
                    while (y < size.height) {
                        drawLine(
                            color = TempleGold.copy(alpha = 0.08f),
                            start = Offset(0f, y),
                            end = Offset(size.width, y),
                            strokeWidth = 1f
                        )
                        y += step
                    }
                }

                // Live OpenStreetMap Georeferenced Tile Grid
                val centerTileX = floor(lonToTileX(centerLon, zoomLevel)).toInt()
                val centerTileY = floor(latToTileY(centerLat, zoomLevel)).toInt()
                val tilesHalfX = (widthPx / tileSizePx / 2f).toInt() + 1
                val tilesHalfY = (heightPx / tileSizePx / 2f).toInt() + 1
                val maxTileIdx = (1 shl zoomLevel) - 1

                for (tx in (centerTileX - tilesHalfX)..(centerTileX + tilesHalfX)) {
                    for (ty in (centerTileY - tilesHalfY)..(centerTileY + tilesHalfY)) {
                        if (tx in 0..maxTileIdx && ty in 0..maxTileIdx) {
                            val screenX = (tx * tileSizePx - centerWorldX) + widthPx / 2f
                            val screenY = (ty * tileSizePx - centerWorldY) + heightPx / 2f
                            val tileUrl = "https://tile.openstreetmap.org/$zoomLevel/$tx/$ty.png"

                            AsyncImage(
                                model = ImageRequest.Builder(context)
                                    .data(tileUrl)
                                    .addHeader("User-Agent", "ShaniShingnapurGuideAndroid/1.0")
                                    .crossfade(false)
                                    .build(),
                                contentDescription = null,
                                contentScale = ContentScale.FillBounds,
                                modifier = Modifier
                                    .offset { IntOffset(screenX.roundToInt(), screenY.roundToInt()) }
                                    .size(with(density) { tileSizePx.toDp() })
                            )
                        }
                    }
                }

                // Subtle dark tint to harmonize OSM tiles with sacred obsidian-gold pins
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(ObsidianVoid.copy(alpha = 0.16f))
                )

                // Plot all filtered georeferenced Shani Shingnapur Markers
                filteredPins.forEach { pin ->
                    val px = (lonToTileX(pin.longitude, zoomLevel) * tileSizePx - centerWorldX) + widthPx / 2f
                    val py = (latToTileY(pin.latitude, zoomLevel) * tileSizePx - centerWorldY) + heightPx / 2f

                    if (px in -60f..(widthPx + 60f) && py in -60f..(heightPx + 60f)) {
                        val isSelected = selectedPin?.id == pin.id
                        val pinColor = pinCategoryColor(pin.category)
                        val pinSizePx = with(density) { (if (isSelected) 44.dp else 36.dp).toPx() }

                        Surface(
                            modifier = Modifier
                                .offset {
                                    IntOffset(
                                        (px - pinSizePx / 2f).roundToInt(),
                                        (py - pinSizePx / 2f).roundToInt()
                                    )
                                }
                                .size(if (isSelected) 44.dp else 36.dp)
                                .clip(CircleShape)
                                .clickable {
                                    selectedPin = pin
                                    centerLat = pin.latitude
                                    centerLon = pin.longitude
                                }
                                .testTag("map_pin_${pin.id}"),
                            shape = CircleShape,
                            color = if (isSelected) BrightGold else ObsidianVoid.copy(alpha = 0.92f),
                            border = BorderStroke(
                                width = if (isSelected) 2.5.dp else 1.8.dp,
                                color = if (isSelected) SacredSaffron else pinColor
                            ),
                            shadowElevation = if (isSelected) 8.dp else 3.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = pinCategoryIcon(pin.category),
                                    contentDescription = pin.name.get(language),
                                    tint = if (isSelected) ObsidianVoid else pinColor,
                                    modifier = Modifier.size(if (isSelected) 22.dp else 18.dp)
                                )
                            }
                        }
                    }
                }

                // Map Controls Overlay (Zoom +, Zoom -, Recenter Temple, Locate Me)
                Column(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MapControlButton(
                        icon = Icons.Default.Add,
                        contentDescription = "Zoom in",
                        tag = "map_zoom_in",
                        onClick = { zoomLevel = (zoomLevel + 1).coerceAtMost(18) }
                    )
                    MapControlButton(
                        icon = Icons.Default.Remove,
                        contentDescription = "Zoom out",
                        tag = "map_zoom_out",
                        onClick = { zoomLevel = (zoomLevel - 1).coerceAtLeast(14) }
                    )
                    MapControlButton(
                        icon = Icons.Default.TempleHindu,
                        contentDescription = AppStrings.recenterTemple.get(language),
                        tag = "map_recenter_temple",
                        onClick = {
                            centerLat = TempleDataRepository.TEMPLE_LAT
                            centerLon = TempleDataRepository.TEMPLE_LON
                            zoomLevel = 16
                            selectedPin = TempleDataRepository.mapPins.first()
                        }
                    )
                    MapControlButton(
                        icon = Icons.Default.MyLocation,
                        contentDescription = AppStrings.enableLocation.get(language),
                        tag = "map_locate_me",
                        onClick = {
                            locationPermissionLauncher.launch(
                                arrayOf(
                                    Manifest.permission.ACCESS_FINE_LOCATION,
                                    Manifest.permission.ACCESS_COARSE_LOCATION
                                )
                            )
                        }
                    )
                }

                // OSM Attribution Pill
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(8.dp),
                    shape = RoundedCornerShape(6.dp),
                    color = ObsidianVoid.copy(alpha = 0.72f)
                ) {
                    Text(
                        text = "© OpenStreetMap • ${filteredPins.size} places",
                        style = MaterialTheme.typography.labelSmall,
                        color = SoftParchment,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
        }

        // Selected Marker Detail Sheet Card
        val activePin = selectedPin ?: filteredPins.firstOrNull()
        if (activePin != null) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                shape = RoundedCornerShape(18.dp),
                color = ObsidianCard,
                border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.35f))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = activePin.imageRes),
                            contentDescription = activePin.name.get(language),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(68.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = activePin.name.get(language),
                                style = MaterialTheme.typography.titleMedium,
                                color = WarmIvory,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = activePin.address.get(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = BrightGold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = activePin.details.get(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = SoftParchment,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            val distLabel = if (activePin.distanceFromTempleMeters == 0) {
                                "Center Landmark (PIN 414105)"
                            } else {
                                "${ExternalIntents.formatMeters(activePin.distanceFromTempleMeters)} ${AppStrings.fromTemple.get(language)}"
                            }
                            Text(
                                text = distLabel,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = SacredSaffron
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                ExternalIntents.openGoogleMapsNavigation(
                                    context = context,
                                    latitude = activePin.latitude,
                                    longitude = activePin.longitude,
                                    label = activePin.name.get(language),
                                    walking = true
                                )
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("map_walk_btn"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = TempleGold,
                                contentColor = ObsidianVoid
                            ),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.DirectionsWalk,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(AppStrings.walkingDirections.get(language))
                        }

                        Button(
                            onClick = {
                                ExternalIntents.openGoogleMapsNavigation(
                                    context = context,
                                    latitude = activePin.latitude,
                                    longitude = activePin.longitude,
                                    label = activePin.name.get(language),
                                    walking = false
                                )
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("map_drive_btn"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SacredSaffron,
                                contentColor = ObsidianVoid
                            ),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.DirectionsCar,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(AppStrings.drivingDirections.get(language))
                        }

                        OutlinedButton(
                            onClick = {
                                ExternalIntents.openGoogleMapsPin(
                                    context = context,
                                    latitude = activePin.latitude,
                                    longitude = activePin.longitude,
                                    label = activePin.name.get(language)
                                )
                            },
                            modifier = Modifier.testTag("map_open_gmaps_btn"),
                            border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.5f)),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp)
                        ) {
                            Text("Maps", color = BrightGold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MapControlButton(
    icon: ImageVector,
    contentDescription: String,
    tag: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier
            .size(44.dp)
            .testTag(tag),
        shape = CircleShape,
        color = ObsidianVoid.copy(alpha = 0.9f),
        border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.5f)),
        shadowElevation = 4.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = BrightGold,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

private fun pinCategoryIcon(cat: MapCategory): ImageVector = when (cat) {
    MapCategory.TEMPLE -> Icons.Default.TempleHindu
    MapCategory.HOTEL -> Icons.Default.Hotel
    MapCategory.FOOD -> Icons.Default.Restaurant
    MapCategory.PARKING -> Icons.Default.LocalParking
    MapCategory.FACILITIES -> Icons.Default.WaterDrop
    MapCategory.MEDICAL -> Icons.Default.LocalHospital
    MapCategory.TRANSIT -> Icons.Default.DirectionsBus
    else -> Icons.Default.Place
}

private fun pinCategoryColor(cat: MapCategory): Color = when (cat) {
    MapCategory.TEMPLE -> SacredSaffron
    MapCategory.HOTEL -> BrightGold
    MapCategory.FOOD -> Color(0xFFFFA94D)
    MapCategory.PARKING -> InfoTeal
    MapCategory.FACILITIES -> Color(0xFF63B3ED)
    MapCategory.MEDICAL -> AlertCrimson
    MapCategory.TRANSIT -> CrowdLowGreen
    else -> TempleGold
}

private fun lonToTileX(lon: Double, zoom: Int): Double {
    return (lon + 180.0) / 360.0 * 2.0.pow(zoom)
}

private fun latToTileY(lat: Double, zoom: Int): Double {
    val rad = Math.toRadians(lat)
    return (1.0 - ln(tan(rad) + 1.0 / cos(rad)) / PI) / 2.0 * 2.0.pow(zoom)
}

private fun tileXToLon(x: Double, zoom: Int): Double {
    return x / 2.0.pow(zoom) * 360.0 - 180.0
}

private fun tileYToLat(y: Double, zoom: Int): Double {
    val n = PI - 2.0 * PI * y / 2.0.pow(zoom)
    return Math.toDegrees(atan(sinh(n)))
}
