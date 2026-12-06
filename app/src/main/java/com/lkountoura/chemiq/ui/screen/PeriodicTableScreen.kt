package com.lkountoura.chemiq.ui.screen


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lkountoura.chemiq.ui.component.common.ButtonActionsEvents
import com.lkountoura.chemiq.ui.component.common.ChemiQButton
import com.lkountoura.chemiq.ui.component.common.TopBarNavigation
import com.lkountoura.chemiq.ui.component.common.TopBarNavigationEvents
import com.lkountoura.chemiq.ui.component.periodicPage.PeriodicFeedback
import com.lkountoura.chemiq.ui.component.periodicPage.PeriodicPrompt
import com.lkountoura.chemiq.ui.component.periodicPage.PeriodicScore
import com.lkountoura.chemiq.ui.component.periodicPage.PeriodicTableCard
import com.lkountoura.chemiq.viewmodel.PeriodicTableNavigation
import com.lkountoura.chemiq.viewmodel.PeriodicTableScreenViewModel

@Composable
fun PeriodicTableScreen(
    viewModel: PeriodicTableScreenViewModel = hiltViewModel(),
    onNavigate: (PeriodicTableNavigation) -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.navigation.collect { event ->
            onNavigate(event)
        }
    }

    val events = PeriodicTableScreenEvents(
        onBackPressed = { viewModel.onBackPressed() },
        onElementPressed = { tag -> viewModel.onElementPressed(tag) },
        onHintPressed = { viewModel.onHintPressed() },
        onNextPressed = { viewModel.onNextPressed() }
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F4FA))
    ) {

        uiState.topBarNavigationState?.let { topBarState ->
            TopBarNavigation(
                state = topBarState,
                events = TopBarNavigationEvents(
                    onNavigationPressed = { events.onBackPressed() }
                )
            )
        }


        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            uiState.promptState?.let { promptState ->
                PeriodicPrompt(state = promptState)
            }

            uiState.tableState?.let { tableState ->
                PeriodicTableCard(
                    state = tableState,
                    onElementPressed = { tag -> events.onElementPressed(tag) }
                )
            }

            uiState.feedbackState?.let { feedbackState ->
                PeriodicFeedback(state = feedbackState)
            }

            uiState.scoreState?.let { scoreState ->
                PeriodicScore(state = scoreState)
            }
        }


        uiState.buttonState?.let { buttonState ->
            ChemiQButton(
                state = buttonState,
                events = ButtonActionsEvents(
                    onSecondaryButtonPressed = { events.onHintPressed() },
                    onMainButtonPressed = { events.onNextPressed() }
                ),
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
            )
        }
    }
}

data class PeriodicTableScreenEvents(
    val onBackPressed: () -> Unit = {},
    val onElementPressed: (tag: String) -> Unit = {},
    val onHintPressed: () -> Unit = {},
    val onNextPressed: () -> Unit = {},
)