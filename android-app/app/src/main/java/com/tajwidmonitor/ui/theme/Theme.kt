package com.tajwidmonitor.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Light Color Scheme
private val LightColorScheme = lightColorScheme(
    primary = PrimaryGreen,
    onPrimary = Color.White,
    primaryContainer = ChipBackgroundLight,
    onPrimaryContainer = PrimaryGreenDark,
    
    secondary = AccentGold,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFEF3C7), // Light amber
    onSecondaryContainer = AccentGoldDark,
    
    tertiary = PrimaryGreenLight,
    onTertiary = Color.White,
    tertiaryContainer = ChipBackgroundLight,
    onTertiaryContainer = PrimaryGreenDark,
    
    background = BackgroundLight,
    onBackground = TextPrimaryLight,
    
    surface = SurfaceLight,
    onSurface = TextPrimaryLight,
    surfaceVariant = Color(0xFFF5F5F4), // Stone-100
    onSurfaceVariant = TextSecondaryLight,
    
    outline = CardBorderLight,
    outlineVariant = DividerLight,
    
    error = ErrorRed,
    onError = Color.White,
    errorContainer = Color(0xFFFEE2E2),
    onErrorContainer = Color(0xFF991B1B),
    
    inverseSurface = SurfaceDark,
    inverseOnSurface = TextPrimaryDark,
    inversePrimary = PrimaryBright,
    
    scrim = Color.Black.copy(alpha = 0.32f)
)

// Dark Color Scheme
private val DarkColorScheme = darkColorScheme(
    primary = PrimaryBright,
    onPrimary = BackgroundDark,
    primaryContainer = PrimaryGreenDark,
    onPrimaryContainer = Color(0xFFA7F3D0), // Emerald 200
    
    secondary = AccentGold,
    onSecondary = BackgroundDark,
    secondaryContainer = AccentGoldDark,
    onSecondaryContainer = Color(0xFFFDE68A), // Amber 200
    
    tertiary = PrimaryGreen,
    onTertiary = BackgroundDark,
    tertiaryContainer = PrimaryGreenDark,
    onTertiaryContainer = Color(0xFFA7F3D0),
    
    background = BackgroundDark,
    onBackground = TextPrimaryDark,
    
    surface = SurfaceDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = SurfaceDarkVariant,
    onSurfaceVariant = TextSecondaryDark,
    
    outline = CardBorderDark,
    outlineVariant = DividerDark,
    
    error = Color(0xFFF87171),
    onError = Color(0xFF7F1D1D),
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = Color(0xFFFECACA),
    
    inverseSurface = SurfaceLight,
    inverseOnSurface = TextPrimaryLight,
    inversePrimary = PrimaryGreen,
    
    scrim = Color.Black.copy(alpha = 0.32f)
)

@Composable
fun TajwidMonitorTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Disabled to maintain brand colors
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Set status bar color
            window.statusBarColor = colorScheme.background.toArgb()
            // Set navigation bar color
            window.navigationBarColor = colorScheme.surface.toArgb()
            
            // Configure system bars appearance
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = TajwidTypography,
        shapes = TajwidShapes,
        content = content
    )
}

// Extension values for easy access to custom colors not in MaterialTheme
object TajwidColors {
    val success: Color @Composable get() = SuccessGreen
    val warning: Color @Composable get() = WarningOrange
    val info: Color @Composable get() = InfoBlue
    
    val gradeA: Color @Composable get() = GradeA
    val gradeB: Color @Composable get() = GradeB
    val gradeC: Color @Composable get() = GradeC
    val gradeD: Color @Composable get() = GradeD
    
    val textMuted: Color @Composable get() = if (isSystemInDarkTheme()) TextSecondaryDark else TextSecondaryLight
    val divider: Color @Composable get() = if (isSystemInDarkTheme()) DividerDark else DividerLight
    val chipBackground: Color @Composable get() = if (isSystemInDarkTheme()) ChipBackgroundDark else ChipBackgroundLight
}
