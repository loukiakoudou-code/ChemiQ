package com.lkountoura.chemiq.provider

import com.lkountoura.chemiq.R
import com.lkountoura.chemiq.data.dto.SettingsDTO
import com.lkountoura.chemiq.ui.component.settingsPage.SettingsActionRowState
import com.lkountoura.chemiq.ui.component.settingsPage.SettingsToggleRowState
import com.lkountoura.chemiq.ui.state.SettingsScreenState
import javax.inject.Inject

class SettingsScreenProvider @Inject constructor() {

    fun provideEmpty(): SettingsScreenState = SettingsScreenState.Empty

    fun provideData(
        settings: SettingsDTO,
        isResetDialogOpen: Boolean = false,
        isAboutDialogOpen: Boolean = false,
    ): SettingsScreenState {
        return SettingsScreenState.Data(
            soundState = SettingsToggleRowState(
                tag = TAG_SOUND,
                title = "Ήχοι",
                subtitle = "Εφέ για σωστές και λάθος απαντήσεις",
                icon = R.drawable.ic_volume,
                isChecked = settings.soundEnabled
            ),
            vibrationState = SettingsToggleRowState(
                tag = TAG_VIBRATION,
                title = "Δόνηση",
                subtitle = "Σε κάθε απάντηση",
                icon = R.drawable.ic_vibrate,
                isChecked = settings.vibrationEnabled
            ),
            resetState = SettingsActionRowState(
                tag = TAG_RESET,
                title = "Επαναφορά προόδου",
                subtitle = "Διαγράφει XP, badges και στατιστικά",
                icon = R.drawable.ic_trash,
                isDanger = true
            ),
            aboutState = SettingsActionRowState(
                tag = TAG_ABOUT,
                title = "Σχετικά με την εφαρμογή",
                icon = R.drawable.ic_info
            ),
            isResetDialogOpen = isResetDialogOpen,
            isAboutDialogOpen = isAboutDialogOpen
        )
    }

    companion object {
        const val TAG_SOUND = "sound"
        const val TAG_VIBRATION = "vibration"
        const val TAG_RESET = "reset"
        const val TAG_ABOUT = "about"
    }
}