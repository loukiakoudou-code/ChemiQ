package com.lkountoura.chemiq.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.lkountoura.chemiq.database.entities.SettingsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SettingsDao {

    @Upsert
    fun storeSettings(settings: SettingsEntity)

    @Query("SELECT * FROM settings WHERE id = 1")
    fun observeSettings(): Flow<SettingsEntity?>

    @Query("DELETE FROM xp")
    fun deleteXp()

    @Query("DELETE FROM gameResult")
    fun deleteResults()

    @Query("DELETE FROM review_question")
    fun deleteReviewQuestions()
}