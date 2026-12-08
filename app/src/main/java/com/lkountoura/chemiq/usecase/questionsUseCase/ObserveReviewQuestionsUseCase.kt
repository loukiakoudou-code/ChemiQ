package com.lkountoura.chemiq.usecase.questionsUseCase

import com.lkountoura.chemiq.data.dto.ReviewQuestionDTO
import com.lkountoura.chemiq.data.repository.question.QuestionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface ObserveReviewQuestionsUseCase {
    fun execute(): Flow<List<ReviewQuestionDTO>>
}

class ObserveReviewQuestionsUseCaseImpl @Inject constructor(
    private val repository: QuestionRepository,
) : ObserveReviewQuestionsUseCase {
    override fun execute(): Flow<List<ReviewQuestionDTO>> {
        return repository.observeReviewQuestions()
    }
}