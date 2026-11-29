package com.lkountoura.chemiq.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "periodic_question")
data class PeriodicQuestionEntity(
    @PrimaryKey
    val id: Int,
    val text: String,
    val answerZ: Int
)
