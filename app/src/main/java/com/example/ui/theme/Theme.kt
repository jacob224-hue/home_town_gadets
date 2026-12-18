package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val HomeTownColorScheme = lightColorScheme(
    primary = TealPrimary,
    onPrimary = Color.White,
    primaryContainer = TealMintTint,
    onPrimaryContainer = TealPrimaryDark,
    secondary = TealPrimaryDark,
    onSecondary = Color.White,
    secondaryContainer = SurfaceSearchFill,
    onSecondaryContainer = InkDark,
    background = SurfaceCanvasWhite,
    onBackground = InkDark,
    surface = SurfaceCanvasWhite,
    onSurface = InkDark,
    surfaceVariant = SurfaceImageGray,
    onSurfaceVariant = InkMuted,
    outline = BorderHairline,
    outlineVariant = BorderInputLight,
    error = DangerRed,
    onError = Color.White
)

private val HomeTownShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp)
)

@Composable
fun HomeTownGeatesTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = HomeTownColorScheme,
        typography = HomeTownTypography,
        shapes = HomeTownShapes,
        content = content
    )
}
