package com.lkountoura.chemiq.usecase.settingsUseCase

import com.lkountoura.chemiq.data.repository.settings.SettingsRepository
import javax.inject.Inject

interface ResetProgressUseCase {
    suspend fun execute()
}

class ResetProgressUseCaseImpl @Inject constructor(
    val repository: SettingsRepository
) : ResetProgressUseCase {
    override suspend fun execute() {
        repository.resetProgress()
    }
}