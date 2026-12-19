package com.lkountoura.chemiq.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lkountoura.chemiq.ui.component.settingsPage.AboutDialog
import com.lkountoura.chemiq.ui.component.settingsPage.ResetProgressDialog
import com.lkountoura.chemiq.ui.component.settingsPage.SettingsActionRow
import com.lkountoura.chemiq.ui.component.settingsPage.SettingsToggleRow
import com.lkountoura.chemiq.viewmodel.SettingsScreenViewModel

@Composable
fun SettingsScreen(
    viewModel: SettingsScreenViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val events = SettingsScreenEvents(
        onToggle = { tag -> viewModel.onToggle(tag) },
        onActionPressed = { tag -> viewModel.onActionPressed(tag) },
        onResetCancel = { viewModel.onResetCancel() },
        onResetConfirm = { viewModel.onResetConfirm() },
        onAboutDismiss = { viewModel.onAboutDismiss() },

        )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F4FA))
            .verticalScroll(rememberScrollState())
            .padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 16.dp)
    ) {
        Text(
            text = "Ρυθμίσεις",
            color = Color(0xFF16132B),
            fontSize = 24.sp,
            lineHeight = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        SettingsGroupLabel(text = "ΓΕΝΙΚΑ")
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
        ) {
            uiState.soundState?.let { soundState ->
                SettingsToggleRow(
                    state = soundState,
                    onToggle = { tag -> events.onToggle(tag) }
                )
            }
            HorizontalDivider(
                modifier = Modifier.padding(start = 70.dp),
                color = Color(0xFFF0EEF6)
            )
            uiState.vibrationState?.let { vibrationState ->
                SettingsToggleRow(
                    state = vibrationState,
                    onToggle = { tag -> events.onToggle(tag) }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        SettingsGroupLabel(text = "ΔΕΔΟΜΕΝΑ")
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
        ) {
            uiState.resetState?.let { resetState ->
                SettingsActionRow(
                    state = resetState,
                    onPressed = { tag -> events.onActionPressed(tag) }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        SettingsGroupLabel(text = "ΠΛΗΡΟΦΟΡΙΕΣ")
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
        ) {
            uiState.aboutState?.let { aboutState ->
                SettingsActionRow(
                    state = aboutState,
                    onPressed = { tag -> events.onActionPressed(tag) }
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Χημεία Α΄ Λυκείου",
            color = Color(0xFF9A97AE),
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Text(
            text = "Έκδοση 1.0",
            color = Color(0xFF9A97AE),
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }

    if (uiState.isResetDialogOpen) {
        ResetProgressDialog(
            onCancel = { events.onResetCancel() },
            onConfirm = { events.onResetConfirm() }
        )
    }

    if (uiState.isAboutDialogOpen) {
        AboutDialog(
            onClose = { events.onAboutDismiss() }
        )
    }
}

@Composable
private fun SettingsGroupLabel(text: String) {
    Text(
        text = text,
        color = Color(0xFF9A97AE),
        fontSize = 11.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
    )
}

data class SettingsScreenEvents(
    val onToggle: (tag: String) -> Unit = {},
    val onActionPressed: (tag: String) -> Unit = {},
    val onResetCancel: () -> Unit = {},
    val onResetConfirm: () -> Unit = {},
    val onAboutDismiss: () -> Unit = {},
)