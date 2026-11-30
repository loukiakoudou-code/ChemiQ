package com.lkountoura.chemiq.ui.component.periodicPage

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
fun PeriodicFeedback(
    state: PeriodicFeedbackState,
    modifier: Modifier = Modifier,
) {
    val status = state.status
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(status.backgroundColor)
            .border(1.5.dp, status.color, shape)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                painter = painterResource(status.icon),
                contentDescription = null,
                tint = status.color,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = status.title,
                color = status.color,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )
            state.xpText?.let { xpText ->
                Text(
                    text = xpText,
                    color = Color(0xFFF5A524),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(Color.White)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }


        Text(
            text = state.description,
            color = Color(0xFF5E5A78),
            fontSize = 13.sp,
            lineHeight = 18.sp
        )
    }
}

data class PeriodicFeedbackState(
    val status: PeriodicFeedbackStatus = PeriodicFeedbackStatus.CORRECT,
    val description: String = "",
    val xpText: String? = null,
)

enum class PeriodicFeedbackStatus(
    val title: String,
    val color: Color,
    val backgroundColor: Color,
    @param:DrawableRes val icon: Int,
) {
    CORRECT(
        title = "Σωστό!",
        color = Color(0xFF12A150),
        backgroundColor = Color(0xFFE3F7EC),
        icon = R.drawable.ic_check_circle
    ),
    WRONG(
        title = "Λάθος",
        color = Color(0xFFE5484D),
        backgroundColor = Color(0xFFFDECEC),
        icon = R.drawable.ic_x_circle
    ),
}