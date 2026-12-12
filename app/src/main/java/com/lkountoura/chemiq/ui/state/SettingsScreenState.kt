package com.lkountoura.chemiq.ui.state

import androidx.compose.runtime.Stable
import com.lkountoura.chemiq.ui.component.settingsPage.SettingsActionRowState
import com.lkountoura.chemiq.ui.component.settingsPage.SettingsToggleRowState

@Stable
sealed class SettingsScreenState(
    open val soundState: SettingsToggleRowState? = null,
    open val vibrationState: SettingsToggleRowState? = null,
    open val resetState: SettingsActionRowState? = null,
    open val aboutState: SettingsActionRowState? = null,
    open val isResetDialogOpen: Boolean = false,
    open val isAboutDialogOpen: Boolean = false,
) {
    data class Data(
        override val soundState: SettingsToggleRowState,
        override val vibrationState: SettingsToggleRowState,
        override val resetState: SettingsActionRowState,
        override val aboutState: SettingsActionRowState,
        override val isResetDialogOpen: Boolean,
        override val isAboutDialogOpen: Boolean,
    ) : SettingsScreenState(
        soundState = soundState,
        vibrationState = vibrationState,
        resetState = resetState,
        aboutState = aboutState,
        isResetDialogOpen = isResetDialogOpen,
        isAboutDialogOpen = isAboutDialogOpen,
    )

    data object Empty : SettingsScreenState()
}