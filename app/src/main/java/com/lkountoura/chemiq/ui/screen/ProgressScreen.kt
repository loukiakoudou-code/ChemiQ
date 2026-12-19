package com.lkountoura.chemiq.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lkountoura.chemiq.ui.component.progressPage.BadgeItem
import com.lkountoura.chemiq.ui.component.progressPage.ProgressLevelCard
import com.lkountoura.chemiq.ui.component.progressPage.TopicProgressRow
import com.lkountoura.chemiq.ui.component.settingsPage.SettingsActionRow
import com.lkountoura.chemiq.viewmodel.ProgressNavigation
import com.lkountoura.chemiq.viewmodel.ProgressScreenViewModel

@Composable
fun ProgressScreen(
    viewModel: ProgressScreenViewModel = hiltViewModel(),
    onNavigate: (ProgressNavigation) -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.navigation.collect { event ->
            onNavigate(event)
        }
    }

    val events = ProgressScreenEvents(
        onStatsPressed = { viewModel.onStatsPressed() },
    )

    val cardShape = RoundedCornerShape(20.dp)
    val cardModifier = Modifier
        .fillMaxWidth()
        .shadow(elevation = 4.dp, shape = cardShape, spotColor = Color(0x2616132B))
        .background(Color.White, cardShape)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F4FA))
            .verticalScroll(rememberScrollState())
            .padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Η πρόοδός μου",
            color = Color(0xFF16132B),
            fontSize = 24.sp,
            lineHeight = 30.sp,
            fontWeight = FontWeight.Bold
        )

        uiState.levelCardState?.let { levelCardState ->
            ProgressLevelCard(state = levelCardState)
        }

        Column(
            modifier = cardModifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Επιτυχία ανά ενότητα",
                color = Color(0xFF16132B),
                fontSize = 17.sp,
                lineHeight = 22.sp,
                fontWeight = FontWeight.SemiBold
            )
            for (topicState in uiState.topicStates) {
                TopicProgressRow(state = topicState)
            }
        }

        Column(
            modifier = cardModifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Badges",
                    color = Color(0xFF16132B),
                    fontSize = 17.sp,
                    lineHeight = 22.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = uiState.badgesCountText,
                    color = Color(0xFF9A97AE),
                    fontSize = 12.sp,
                    lineHeight = 16.sp
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                for (badgeState in uiState.badgeStates) {
                    BadgeItem(state = badgeState)
                }
            }
        }

        uiState.statsRowState?.let { statsRowState ->
            Column(
                modifier = cardModifier
            ) {
                SettingsActionRow(
                    state = statsRowState,
                    onPressed = { events.onStatsPressed() }
                )
            }
        }
    }
}

data class ProgressScreenEvents(
    val onStatsPressed: () -> Unit = {},
)