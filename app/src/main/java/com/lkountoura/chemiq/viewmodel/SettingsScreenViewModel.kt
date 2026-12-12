package com.lkountoura.chemiq.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lkountoura.chemiq.data.dto.SettingsDTO
import com.lkountoura.chemiq.provider.SettingsScreenProvider
import com.lkountoura.chemiq.ui.state.SettingsScreenState
import com.lkountoura.chemiq.usecase.settingsUseCase.ObserveSettingsUseCase
import com.lkountoura.chemiq.usecase.settingsUseCase.ResetProgressUseCase
import com.lkountoura.chemiq.usecase.settingsUseCase.StoreSettingsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsScreenViewModel @Inject constructor(
    val provider: SettingsScreenProvider,
    val observeSettingsUseCase: ObserveSettingsUseCase,
    val storeSettingsUseCase: StoreSettingsUseCase,
    val resetProgressUseCase: ResetProgressUseCase,
) : ViewModel() {

    private var _uiState: MutableStateFlow<SettingsScreenState> =
        MutableStateFlow<SettingsScreenState>(provider.provideEmpty())
    val uiState: MutableStateFlow<SettingsScreenState>
        get() = _uiState

    private var settings = SettingsDTO(soundEnabled = true, vibrationEnabled = false)
    private var isResetDialogOpen = false
    private var isAboutDialogOpen = false

    init {
        observeSettings()
    }

    private fun observeSettings() {
        viewModelScope.launch {
            observeSettingsUseCase.execute().collect { newSettings ->
                settings = newSettings
                updateScreen()
            }
        }
    }

    private fun updateScreen() {
        _uiState.value = provider.provideData(
            settings = settings,
            isResetDialogOpen = isResetDialogOpen,
            isAboutDialogOpen = isAboutDialogOpen
        )
    }

    fun onToggle(tag: String) {
        var soundEnabled = settings.soundEnabled
        var vibrationEnabled = settings.vibrationEnabled

        if (tag == SettingsScreenProvider.TAG_SOUND) {
            soundEnabled = !soundEnabled
        }
        if (tag == SettingsScreenProvider.TAG_VIBRATION) {
            vibrationEnabled = !vibrationEnabled
        }

        viewModelScope.launch {
            storeSettingsUseCase.execute(
                soundEnabled = soundEnabled,
                vibrationEnabled = vibrationEnabled
            )
        }
    }

    fun onActionPressed(tag: String) {
        if (tag == SettingsScreenProvider.TAG_RESET) {
            isResetDialogOpen = true
        }
        if (tag == SettingsScreenProvider.TAG_ABOUT) {
            isAboutDialogOpen = true
        }
        updateScreen()
    }

    fun onResetCancel() {
        isResetDialogOpen = false
        updateScreen()
    }

    fun onResetConfirm() {
        viewModelScope.launch {
            resetProgressUseCase.execute()
            isResetDialogOpen = false
            updateScreen()
        }
    }

    fun onAboutDismiss() {
        isAboutDialogOpen = false
        updateScreen()
    }
}