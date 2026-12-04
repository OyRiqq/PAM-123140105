package com.example.pertemuan3pam.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Minimalist White & Orange Theme Palette
val OrangePrimary = Color(0xFFFF6D00)       // Vibrant Pure Orange
val OrangeDark = Color(0xFFE65100)          // Deep Amber Orange
val OrangeLight = Color(0xFFFF9E40)         // Soft Bright Orange
val OrangeContainer = Color(0xFFFFF3E0)     // Very light pastel orange container
val OrangeBorder = Color(0xFFFFCC80)        // Subtle orange border
val OrangeTint = Color(0xFFFFF8F1)          // Background soft warm tint

val SurfaceWhite = Color(0xFFFFFFFF)        // Pure Crisp White
val BackgroundWarm = Color(0xFFFAF8F5)      // Off-white / warm background

val TextPrimary = Color(0xFF1E293B)         // Slate 800 for high readability
val TextSecondary = Color(0xFF64748B)       // Slate 500 for captions & subtitles
val TextMuted = Color(0xFF94A3B8)           // Slate 400 for hints

val ProfileLightColors = lightColorScheme(
    primary = OrangePrimary,
    onPrimary = SurfaceWhite,
    primaryContainer = OrangeContainer,
    onPrimaryContainer = OrangeDark,
    secondary = OrangeDark,
    onSecondary = SurfaceWhite,
    background = BackgroundWarm,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    surfaceVariant = OrangeContainer,
    onSurfaceVariant = TextSecondary,
    outline = OrangeBorder
)

@Composable
fun ProfileTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ProfileLightColors,
        content = content
    )
}
