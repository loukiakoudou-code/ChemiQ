package com.lkountoura.chemiq.ui.component.progressPage

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.lkountoura.chemiq.R

@Composable
fun BadgeItem(
    state: BadgeItemState,
    modifier: Modifier = Modifier,
) {
    if (state.isUnlocked) {
        Box(
            modifier = modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(
                        colors = listOf(state.badge.startColor, state.badge.endColor)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(state.badge.icon),
                contentDescription = state.badge.title,
                tint = Color.White,
                modifier = Modifier.size(22.dp)
            )
        }
    } else {
        Box(
            modifier = modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(Color(0xFFF0EEF6))
                .border(1.5.dp, Color(0xFFCFCBE0), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_lock),
                contentDescription = "Κλειδωμένο",
                tint = Color(0xFF9A97AE),
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Immutable
data class BadgeItemState(
    val badge: Badge,
    val isUnlocked: Boolean,
)

enum class Badge(
    val title: String,
    @param:DrawableRes val icon: Int,
    val startColor: Color,
    val endColor: Color,
) {
    FIRST_STEP("Πρώτο βήμα", R.drawable.ic_award, Color(0xFFFFC24D), Color(0xFFF08A00)),
    STREAK_3("Σερί 3 ημερών", R.drawable.ic_flame, Color(0xFFFF9A5C), Color(0xFFE8478B)),
    PERFECT_QUIZ("Τέλειο Quiz", R.drawable.ic_star, Color(0xFF7C5CFF), Color(0xFF3F25C9)),
    LEVEL_5("Επίπεδο 5", R.drawable.ic_zap, Color(0xFF4FC3F7), Color(0xFF1E88E5)),
    EXPLORER("Εξερευνητής", R.drawable.ic_flask, Color(0xFF34D399), Color(0xFF0E9F6E)),
    XP_500("500 XP", R.drawable.ic_trophy, Color(0xFFF472B6), Color(0xFFBE185D)),
}