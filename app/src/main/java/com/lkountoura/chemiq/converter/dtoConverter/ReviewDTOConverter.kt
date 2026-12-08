package com.lkountoura.chemiq.converter.dtoConverter

import com.lkountoura.chemiq.data.dto.ReviewQuestionDTO
import com.lkountoura.chemiq.database.entities.ReviewQuestionEntity

class ReviewDTOConverter {
    fun convertReviewQuestions(
        reviewEntities: List<ReviewQuestionEntity>,
        today: Long
    ): List<ReviewQuestionDTO> {
        return reviewEntities.map { entity ->
            ReviewQuestionDTO(
                game = entity.game,
                questionId = entity.questionId,
                box = entity.box,
                isDueToday = entity.nextReviewDay <= today
            )
        }
    }
}