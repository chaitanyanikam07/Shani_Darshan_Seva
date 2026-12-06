package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage

private val ShaniSacredDarkColorScheme = darkColorScheme(
    primary = TempleGold,
    onPrimary = ObsidianVoid,
    primaryContainer = GoldMutedSurface,
    onPrimaryContainer = BrightGold,
    secondary = SacredSaffron,
    onSecondary = ObsidianVoid,
    secondaryContainer = SaffronContainer,
    onSecondaryContainer = SaffronGlow,
    tertiary = BrightGold,
    onTertiary = ObsidianVoid,
    tertiaryContainer = SkyIndigo,
    onTertiaryContainer = WarmIvory,
    background = ObsidianVoid,
    onBackground = WarmIvory,
    surface = ObsidianSurface,
    onSurface = WarmIvory,
    surfaceVariant = ObsidianCard,
    onSurfaceVariant = SoftParchment,
    surfaceContainerLowest = ObsidianVoid,
    surfaceContainerLow = ObsidianSurface,
    surfaceContainer = ObsidianCard,
    surfaceContainerHigh = ObsidianElevated,
    surfaceContainerHighest = Color(0xFF302A3A),
    outline = ObsidianOutline,
    outlineVariant = Color(0xFF2B2533),
    error = AlertCrimson,
    onError = WarmIvory,
    errorContainer = Color(0xFF421513),
    onErrorContainer = Color(0xFFFFB4AB)
)

private val ShaniShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ShaniShingnapurTheme(
    language: AppLanguage = AppLanguage.EN,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ShaniSacredDarkColorScheme,
        typography = shaniTypography(language),
        shapes = ShaniShapes,
        content = content
    )
}
