package com.lkountoura.chemiq.data.dto

data class GameResultDTO(
    val time: Long?,
    val seri: Int,
    val correctAnswers: Int,
    val game: String,
    val unitTitle: String?,
    val difficulty: Int?,
    val answeredCount: Int?,
    val playedDay: Long,
)

