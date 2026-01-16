package com.tajwidmonitor.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val TajwidShapes = Shapes(
    // Extra small - for small chips, badges
    extraSmall = RoundedCornerShape(4.dp),
    
    // Small - for buttons, small cards
    small = RoundedCornerShape(8.dp),
    
    // Medium - for cards, dialogs (default 16dp based on UI)
    medium = RoundedCornerShape(16.dp),
    
    // Large - for bottom sheets, large cards (24dp)
    large = RoundedCornerShape(24.dp),
    
    // Extra large - for modals, full-screen dialogs (32dp)
    extraLarge = RoundedCornerShape(32.dp)
)

// Custom shape tokens based on UI designs
object TajwidRadius {
    val None = 0.dp
    val ExtraSmall = 4.dp
    val Small = 8.dp
    val Medium = 12.dp
    val Default = 16.dp     // 1rem
    val Large = 24.dp       // 1.5rem
    val ExtraLarge = 32.dp  // 2rem
    val Full = 9999.dp      // Fully rounded
}

// Pre-defined shapes for common use cases
val ButtonShape = RoundedCornerShape(TajwidRadius.Full)
val CardShape = RoundedCornerShape(TajwidRadius.Default)
val InputShape = RoundedCornerShape(TajwidRadius.Medium)
val BottomSheetShape = RoundedCornerShape(
    topStart = TajwidRadius.ExtraLarge,
    topEnd = TajwidRadius.ExtraLarge,
    bottomStart = 0.dp,
    bottomEnd = 0.dp
)
val AvatarShape = RoundedCornerShape(TajwidRadius.Full)
val ChipShape = RoundedCornerShape(TajwidRadius.Full)
val FloatingActionButtonShape = RoundedCornerShape(TajwidRadius.Full)
