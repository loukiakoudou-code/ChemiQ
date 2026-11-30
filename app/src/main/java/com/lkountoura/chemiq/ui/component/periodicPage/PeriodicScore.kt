package com.lkountoura.chemiq.ui.component.periodicPage


import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PeriodicScore(
    state: PeriodicScoreState,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Color.White)
            .border(1.dp, Color(0xFFE7E4F0), shape)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color(0xFF12A150), CircleShape)
                )
                Text(
                    text = "Σωστές: ${state.correct}",
                    color = Color(0xFF16132B),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }


            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color(0xFFE5484D), CircleShape)
                )
                Text(
                    text = "Λάθη: ${state.wrong}",
                    color = Color(0xFF16132B),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "Ερώτηση ${state.number} / ${state.total}",
                color = Color(0xFF9A97AE),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }


        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Color(0xFFF0EEF6))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction = state.progress)
                    .fillMaxHeight()
                    .background(Color(0xFF0EA5A0), RoundedCornerShape(4.dp))
            )
        }
    }
}

data class PeriodicScoreState(
    val correct: Int = 0,
    val wrong: Int = 0,
    val number: Int = 1,
    val total: Int = 10,
) {
    val progress: Float
        get() = if (total == 0) 0f else number.toFloat() / total
}