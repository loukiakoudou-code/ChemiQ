package com.lkountoura.chemiq.usecase.settingsUseCase

import com.lkountoura.chemiq.data.dto.SettingsDTO
import com.lkountoura.chemiq.data.repository.settings.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface ObserveSettingsUseCase {
    fun execute(): Flow<SettingsDTO>
}

class ObserveSettingsUseCaseImpl @Inject constructor(
    val repository: SettingsRepository
) : ObserveSettingsUseCase {
    override fun execute(): Flow<SettingsDTO> {
        return repository.observeSettings()
    }
}