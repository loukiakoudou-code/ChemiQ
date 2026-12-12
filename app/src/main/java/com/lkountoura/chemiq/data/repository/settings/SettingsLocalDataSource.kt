package com.lkountoura.chemiq.data.repository.settings

import com.lkountoura.chemiq.database.dao.SettingsDao
import com.lkountoura.chemiq.database.entities.SettingsEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

interface SettingsLocalDataSource {
    suspend fun storeSettings(settings: SettingsEntity)
    fun observeSettings(): Flow<SettingsEntity?>
    suspend fun resetProgress()
}

class SettingsLocalDataSourceImpl @Inject constructor(
    val dao: SettingsDao
) : SettingsLocalDataSource {

    override suspend fun storeSettings(settings: SettingsEntity) {
        withContext(Dispatchers.IO) {
            dao.storeSettings(settings)
        }
    }

    override fun observeSettings(): Flow<SettingsEntity?> {
        return dao.observeSettings()
    }

    override suspend fun resetProgress() {
        withContext(Dispatchers.IO) {
            dao.deleteXp()
            dao.deleteResults()
            dao.deleteReviewQuestions()
        }
    }
}