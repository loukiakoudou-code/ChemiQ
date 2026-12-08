package com.lkountoura.chemiq.usecase.questionsUseCase

import com.lkountoura.chemiq.data.repository.question.QuestionRepository
import javax.inject.Inject

interface StoreWrongAnswerUseCase {
    suspend fun execute(game: String, questionId: Int)
}

class StoreWrongAnswerUseCaseImpl @Inject constructor(
    private val repository: QuestionRepository,
) : StoreWrongAnswerUseCase {
    override suspend fun execute(game: String, questionId: Int) {
        repository.storeWrongAnswer(game = game, questionId = questionId)
    }
}
