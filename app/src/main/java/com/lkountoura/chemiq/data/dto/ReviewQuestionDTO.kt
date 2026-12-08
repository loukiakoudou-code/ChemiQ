package com.lkountoura.chemiq.data.dto

data class ReviewQuestionDTO(
    val game: String,
    val questionId: Int,
    val box: Int,
    val isDueToday: Boolean,
)