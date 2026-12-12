package com.lkountoura.chemiq.usecase.settingsUseCase

import com.lkountoura.chemiq.data.repository.settings.SettingsRepository
import javax.inject.Inject

interface StoreSettingsUseCase {
    suspend fun execute(soundEnabled: Boolean, vibrationEnabled: Boolean)
}

class StoreSettingsUseCaseImpl @Inject constructor(
    val repository: SettingsRepository
) : StoreSettingsUseCase {
    override suspend fun execute(soundEnabled: Boolean, vibrationEnabled: Boolean) {
        repository.storeSettings(
            soundEnabled = soundEnabled,
            vibrationEnabled = vibrationEnabled
        )
    }
}