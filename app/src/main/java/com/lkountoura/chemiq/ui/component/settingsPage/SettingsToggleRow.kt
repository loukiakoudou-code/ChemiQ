package com.lkountoura.chemiq.ui.component.settingsPage

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
fun SettingsToggleRow(
    state: SettingsToggleRowState,
    onToggle: (tag: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFEEEAFE)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(state.icon),
                contentDescription = null,
                tint = Color(0xFF5B3DF5),
                modifier = Modifier.size(20.dp)
            )
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = state.title,
                color = Color(0xFF16132B),
                fontSize = 15.sp,
                lineHeight = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = state.subtitle,
                color = Color(0xFF5E5A78),
                fontSize = 12.sp,
                lineHeight = 16.sp
            )
        }

        Switch(
            checked = state.isChecked,
            onCheckedChange = { onToggle(state.tag) },
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color(0xFF5B3DF5),
                uncheckedThumbColor = Color(0xFF9A97AE),
                uncheckedTrackColor = Color(0xFFECEAF3),
                uncheckedBorderColor = Color(0xFFD6D3E3)
            ),
            thumbContent = if (state.isChecked) {
                {
                    Icon(
                        painter = painterResource(R.drawable.ic_check),
                        contentDescription = null,
                        tint = Color(0xFF5B3DF5),
                        modifier = Modifier.size(12.dp)
                    )
                }
            } else {
                null
            }
        )
    }
}

@Immutable
data class SettingsToggleRowState(
    val tag: String,
    val title: String,
    val subtitle: String,
    @param:DrawableRes val icon: Int,
    val isChecked: Boolean,
)