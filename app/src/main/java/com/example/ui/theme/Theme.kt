package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DarkroomColorScheme = darkColorScheme(
    primary = GoldenAmber,
    onPrimary = OnGoldenAmber,
    primaryContainer = AmberContainer,
    onPrimaryContainer = OnAmberContainer,
    secondary = TerracottaAccent,
    onSecondary = OnTerracotta,
    secondaryContainer = TerracottaContainer,
    onSecondaryContainer = OnTerracottaContainer,
    tertiary = StudioSage,
    onTertiary = OnStudioSage,
    tertiaryContainer = StudioSageContainer,
    onTertiaryContainer = OnStudioSageContainer,
    background = ObsidianBg,
    onBackground = ChampagneText,
    surface = DarkroomSurface,
    onSurface = ChampagneText,
    surfaceVariant = DarkroomSurfaceContainer,
    onSurfaceVariant = WarmMutedText,
    surfaceContainerLowest = ObsidianBg,
    surfaceContainerLow = DarkroomSurface,
    surfaceContainer = DarkroomSurfaceContainer,
    surfaceContainerHigh = DarkroomSurfaceHigh,
    outline = DarkroomOutline,
    outlineVariant = DarkroomOutlineVariant
)

private val DaylightColorScheme = lightColorScheme(
    primary = DeepAmber,
    onPrimary = OnDeepAmber,
    primaryContainer = LightAmberContainer,
    onPrimaryContainer = OnLightAmberContainer,
    secondary = DeepTerracotta,
    onSecondary = OnDeepTerracotta,
    secondaryContainer = LightTerracottaContainer,
    onSecondaryContainer = OnLightTerracottaContainer,
    tertiary = DeepSage,
    onTertiary = OnDeepSage,
    tertiaryContainer = LightSageContainer,
    onTertiaryContainer = OnLightSageContainer,
    background = AlabasterBg,
    onBackground = EspressoInk,
    surface = DaylightSurface,
    onSurface = EspressoInk,
    surfaceVariant = DaylightSurfaceContainer,
    onSurfaceVariant = WarmSlateInk,
    surfaceContainerLowest = DaylightSurface,
    surfaceContainerLow = AlabasterBg,
    surfaceContainer = DaylightSurfaceContainer,
    surfaceContainerHigh = DaylightSurfaceHigh,
    outline = DaylightOutline,
    outlineVariant = DaylightOutlineVariant
)

private val ShutterPoseShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ShutterPoseTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkroomColorScheme else DaylightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = ShutterPoseTypography,
        shapes = ShutterPoseShapes,
        content = content
    )
}
