package com.lkountoura.chemiq.ui.component.reviewPage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lkountoura.chemiq.R

@Composable
fun LeitnerBoxCard(
    state: LeitnerBoxCardState,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(state.box.backgroundColor),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_archive),
                contentDescription = null,
                tint = state.box.color,
                modifier = Modifier.size(24.dp)
            )
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = state.box.title,
                    color = Color(0xFF16132B),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                if (state.isToday) {
                    Text(
                        text = "Σήμερα",
                        color = Color(0xFFE5484D),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFFDECEC))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }

            Text(
                text = state.box.subtitle,
                color = Color(0xFF5E5A78),
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF0EEF6))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(state.progress)
                        .fillMaxHeight()
                        .clip(CircleShape)
                        .background(state.box.color)
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = state.count,
                color = Color(0xFF16132B),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "ερωτ.",
                color = Color(0xFF9A97AE),
                fontSize = 12.sp
            )
        }
    }
}

@Immutable
data class LeitnerBoxCardState(
    val box: LeitnerBox,
    val count: String,
    val progress: Float,
    val isToday: Boolean,
)

enum class LeitnerBox(
    val title: String,
    val subtitle: String,
    val color: Color,
    val backgroundColor: Color,
) {
    ONE("Κουτί 1", "κάθε μέρα", Color(0xFFE5484D), Color(0xFFFDECEC)),
    TWO("Κουτί 2", "κάθε 3 μέρες", Color(0xFFF5A524), Color(0xFFFEF3DC)),
    THREE("Κουτί 3", "κάθε 7 μέρες", Color(0xFF12A150), Color(0xFFE3F7EC)),
}