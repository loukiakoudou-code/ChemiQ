package com.lkountoura.chemiq.data.response

import kotlinx.serialization.Serializable

@Serializable
data class PeriodicQuestionResponse(
    val id: Int,
    val text: String,
    val answerZ: Int
)