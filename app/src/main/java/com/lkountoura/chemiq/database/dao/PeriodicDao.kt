package com.lkountoura.chemiq.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.lkountoura.chemiq.database.entities.ElementEntity
import com.lkountoura.chemiq.database.entities.PeriodicQuestionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PeriodicDao {
    @Upsert
    fun storeElements(elements: List<ElementEntity>)

    @Upsert
    fun storePeriodicQuestions(questions: List<PeriodicQuestionEntity>)

    @Query("SELECT * FROM element ORDER BY z")
    fun observeElements(): Flow<List<ElementEntity>>

    @Query("SELECT * FROM periodic_question ORDER BY id")
    fun observePeriodicQuestions(): Flow<List<PeriodicQuestionEntity>>
}