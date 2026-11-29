package com.lkountoura.chemiq.converter

import com.lkountoura.chemiq.data.response.ElementResponse
import com.lkountoura.chemiq.data.response.PeriodicQuestionResponse
import com.lkountoura.chemiq.database.entities.ElementEntity
import com.lkountoura.chemiq.database.entities.PeriodicQuestionEntity

class PeriodicConverter {
    fun convertElements(
        elementResponses: List<ElementResponse>,
    ): List<ElementEntity> {
        return elementResponses.map { response ->
            ElementEntity(
                z = response.z,
                symbol = response.symbol,
                nameGr = response.nameGr,
                period = response.period,
                groupNo = response.groupNo,
                category = response.category
            )
        }
    }

    fun convertQuestions(
        questionResponses: List<PeriodicQuestionResponse>
    ): List<PeriodicQuestionEntity> {
        return questionResponses.map { response ->
            PeriodicQuestionEntity(
                id = response.id,
                text = response.text,
                answerZ = response.answerZ
            )
        }
    }
}