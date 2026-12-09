package com.lkountoura.chemiq.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lkountoura.chemiq.ui.component.common.ButtonActionsEvents
import com.lkountoura.chemiq.ui.component.common.ChemiQButton
import com.lkountoura.chemiq.ui.component.reviewPage.LeitnerBoxCard
import com.lkountoura.chemiq.ui.component.reviewPage.ReviewTodayCard
import com.lkountoura.chemiq.viewmodel.ReviewNavigation
import com.lkountoura.chemiq.viewmodel.ReviewScreenViewModel

@Composable
fun ReviewScreen(
    viewModel: ReviewScreenViewModel = hiltViewModel(),
    onNavigate: (ReviewNavigation) -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.navigation.collect { event ->
            onNavigate(event)
        }
    }

    val events = ReviewScreenEvents(
        onStartPressed = { viewModel.onStartPressed() }
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F4FA))
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column {
                Text(
                    text = "Σύστημα Leitner",
                    color = Color(0xFF5E5A78),
                    fontSize = 14.sp
                )
                Text(
                    text = "Επανάληψη λαθών",
                    color = Color(0xFF16132B),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            uiState.todayCardState?.let { todayCardState ->
                ReviewTodayCard(state = todayCardState)
            }

            Text(
                text = "Όποια ερώτηση απαντάς λάθος μπαίνει στο Κουτί 1. " +
                        "Με κάθε σωστή απάντηση ανεβαίνει ένα κουτί, " +
                        "ενώ με λάθος γυρίζει πίσω στο 1.",
                color = Color(0xFF5E5A78),
                fontSize = 14.sp,
                lineHeight = 20.sp
            )

            for (boxState in uiState.boxStates) {
                LeitnerBoxCard(state = boxState)
            }
        }

        uiState.buttonState?.let { buttonState ->
            ChemiQButton(
                state = buttonState,
                events = ButtonActionsEvents(
                    onMainButtonPressed = { events.onStartPressed() }
                ),
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
            )
        }
    }
}

data class ReviewScreenEvents(
    val onStartPressed: () -> Unit = {},
)