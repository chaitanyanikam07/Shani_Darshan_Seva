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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.AppStrings
import com.example.data.TempleDataRepository
import com.example.model.AppLanguage
import com.example.model.GalleryCategory
import com.example.model.GalleryPhotoItem
import com.example.ui.components.SacredCard
import com.example.ui.components.SacredSubScreenHeader
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianElevated
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SoftParchment
import com.example.ui.theme.TempleGold
import com.example.ui.theme.WarmIvory

@Composable
fun PhotoGalleryScreen(
    language: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf(GalleryCategory.ALL) }
    var activePhoto by remember { mutableStateOf<GalleryPhotoItem?>(null) }

    val filtered = remember(selectedCategory) {
        TempleDataRepository.galleryPhotos.filter {
            selectedCategory == GalleryCategory.ALL || it.category == selectedCategory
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
                    title = AppStrings.quickGallery.get(language),
                    subtitle = AppStrings.templeName.get(language),
                    language = language,
                    onSelectLanguage = onSelectLanguage,
                    onBack = onBack
                )
            }

            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(GalleryCategory.entries) { cat ->
                        val selected = selectedCategory == cat
                        FilterChip(
                            selected = selected,
                            onClick = { selectedCategory = cat },
                            label = { Text(AppStrings.galleryCategoryLabel(cat, language)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = TempleGold,
                                selectedLabelColor = ObsidianVoid,
                                containerColor = ObsidianElevated,
                                labelColor = SoftParchment
                            ),
                            modifier = Modifier.testTag("gallery_cat_${cat.name.lowercase()}")
                        )
                    }
                }
            }

            items(filtered, key = { it.id }) { photo ->
                SacredCard(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .testTag("gallery_item_${photo.id}"),
                    onClick = { activePhoto = photo }
                ) {
                    Image(
                        painter = painterResource(id = photo.imageRes),
                        contentDescription = photo.title.get(language),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                            .clip(RoundedCornerShape(14.dp))
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = photo.title.get(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = WarmIvory,
                            modifier = Modifier.weight(1f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = ObsidianElevated,
                            border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.35f))
                        ) {
                            Text(
                                text = AppStrings.galleryCategoryLabel(photo.category, language),
                                style = MaterialTheme.typography.labelSmall,
                                color = BrightGold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = photo.description.get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftParchment
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = photo.credit.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = TempleGold.copy(alpha = 0.85f)
                    )
                }
            }
        }
    }

    // Full-screen Lightbox Viewer Dialog
    activePhoto?.let { photo ->
        Dialog(
            onDismissRequest = { activePhoto = null },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(ObsidianVoid.copy(alpha = 0.96f))
                    .clickable { activePhoto = null }
                    .padding(16.dp)
            ) {
                IconButton(
                    onClick = { activePhoto = null },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .clip(CircleShape)
                        .background(ObsidianCard)
                        .testTag("lightbox_close_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = BrightGold
                    )
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .fillMaxWidth()
                        .widthIn(max = 720.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = photo.imageRes),
                        contentDescription = photo.title.get(language),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(380.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = photo.title.get(language),
                        style = MaterialTheme.typography.headlineSmall,
                        color = BrightGold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = photo.description.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarmIvory
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = photo.credit.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = SoftParchment
                    )
                }
            }
        }
    }
}
