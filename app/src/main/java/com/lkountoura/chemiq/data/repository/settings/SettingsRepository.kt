package com.lkountoura.chemiq.data.repository.settings

import com.lkountoura.chemiq.data.dto.SettingsDTO
import com.lkountoura.chemiq.database.entities.SettingsEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

interface SettingsRepository {
    fun observeSettings(): Flow<SettingsDTO>
    suspend fun storeSettings(soundEnabled: Boolean, vibrationEnabled: Boolean)
    suspend fun resetProgress()
}

class SettingsRepositoryImpl @Inject constructor(
    val localDataSource: SettingsLocalDataSource
) : SettingsRepository {

    override fun observeSettings(): Flow<SettingsDTO> {
        return localDataSource.observeSettings().map { entity ->
            if (entity == null) {
                SettingsDTO(soundEnabled = true, vibrationEnabled = false)
            } else {
                SettingsDTO(
                    soundEnabled = entity.soundEnabled,
                    vibrationEnabled = entity.vibrationEnabled
                )
            }
        }
    }

    override suspend fun storeSettings(soundEnabled: Boolean, vibrationEnabled: Boolean) {
        localDataSource.storeSettings(
            SettingsEntity(
                id = 1,
                soundEnabled = soundEnabled,
                vibrationEnabled = vibrationEnabled
            )
        )
    }

    override suspend fun resetProgress() {
        localDataSource.resetProgress()
    }
}