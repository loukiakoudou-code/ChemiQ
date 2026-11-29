package com.lkountoura.chemiq.converter.dtoConverter

import com.lkountoura.chemiq.data.dto.ElementDTO
import com.lkountoura.chemiq.data.dto.PeriodicQuestionDTO
import com.lkountoura.chemiq.database.entities.ElementEntity
import com.lkountoura.chemiq.database.entities.PeriodicQuestionEntity

class PeriodicDTOConverter {
    fun convertElements(
        elementEntities: List<ElementEntity>
    ): List<ElementDTO> {
        return elementEntities.map { entity ->
            ElementDTO(
                z = entity.z,
                symbol = entity.symbol,
                name = entity.nameGr,
                period = entity.period,
                group = entity.groupNo,
                category = entity.category
            )
        }
    }

    fun convertQuestions(
        questionEntities: List<PeriodicQuestionEntity>
    ): List<PeriodicQuestionDTO> {
        return questionEntities.map { entity ->
            PeriodicQuestionDTO(
                id = entity.id,
                text = entity.text,
                answerZ = entity.answerZ
            )
        }
    }
}