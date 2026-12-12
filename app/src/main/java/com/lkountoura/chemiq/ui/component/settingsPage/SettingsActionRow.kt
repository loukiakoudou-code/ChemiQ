package com.lkountoura.chemiq.ui.component.settingsPage

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
fun SettingsActionRow(
    state: SettingsActionRowState,
    onPressed: (tag: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var iconColor = Color(0xFF5B3DF5)
    var iconBackground = Color(0xFFEEEAFE)
    var titleColor = Color(0xFF16132B)
    if (state.isDanger) {
        iconColor = Color(0xFFE5484D)
        iconBackground = Color(0xFFFDECEC)
        titleColor = Color(0xFFE5484D)
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onPressed(state.tag) }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(iconBackground),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(state.icon),
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(20.dp)
            )
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = state.title,
                color = titleColor,
                fontSize = 15.sp,
                lineHeight = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
            state.subtitle?.let { subtitle ->
                Text(
                    text = subtitle,
                    color = Color(0xFF5E5A78),
                    fontSize = 12.sp,
                    lineHeight = 16.sp
                )
            }
        }

        Icon(
            painter = painterResource(R.drawable.ic_chevron_right),
            contentDescription = null,
            tint = Color(0xFF9A97AE),
            modifier = Modifier.size(20.dp)
        )
    }
}

@Immutable
data class SettingsActionRowState(
    val tag: String,
    val title: String,
    val subtitle: String? = null,
    @param:DrawableRes val icon: Int,
    val isDanger: Boolean = false,
)