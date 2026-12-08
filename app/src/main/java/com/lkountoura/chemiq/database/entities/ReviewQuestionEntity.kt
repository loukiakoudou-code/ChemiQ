package com.lkountoura.chemiq.database.entities

import androidx.room.Entity

// Keyed by the stable question id, not QuestionEntity.uuid, which changes when the question text changes.
@Entity(tableName = "review_question", primaryKeys = ["game", "questionId"])
data class ReviewQuestionEntity(
    val game: String,
    val questionId: Int,
    val box: Int,
    val nextReviewDay: Long,
)
