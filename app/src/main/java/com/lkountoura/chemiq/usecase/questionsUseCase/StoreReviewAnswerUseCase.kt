package com.lkountoura.chemiq.usecase.questionsUseCase

import com.lkountoura.chemiq.data.repository.question.QuestionRepository
import javax.inject.Inject

interface StoreReviewAnswerUseCase {
    suspend fun execute(game: String, questionId: Int, box: Int, isCorrect: Boolean)
}

class StoreReviewAnswerUseCaseImpl @Inject constructor(
    private val repository: QuestionRepository,
) : StoreReviewAnswerUseCase {
    override suspend fun execute(game: String, questionId: Int, box: Int, isCorrect: Boolean) {
        repository.storeReviewAnswer(
            game = game,
            questionId = questionId,
            box = box,
            isCorrect = isCorrect
        )
    }
}