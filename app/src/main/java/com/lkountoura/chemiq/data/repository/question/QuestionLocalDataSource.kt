package com.lkountoura.chemiq.data.repository.question

import com.lkountoura.chemiq.database.dao.QuestionDao
import com.lkountoura.chemiq.database.entities.GameResultEntity
import com.lkountoura.chemiq.database.entities.QuestionEntity
import com.lkountoura.chemiq.database.entities.ReviewQuestionEntity
import com.lkountoura.chemiq.database.entities.XpEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

interface QuestionLocalDataSource {
    suspend fun storeQuestions(questions: List<QuestionEntity>)

    suspend fun storeResults(results: GameResultEntity)

    suspend fun storeXp(xp: XpEntity)

    fun observeQuestions(
        unitId: Int,
        difficulty: Int
    ): Flow<List<QuestionEntity>>

    suspend fun storeReviewQuestion(reviewQuestion: ReviewQuestionEntity)

    fun observeReviewQuestionsCount(): Flow<Int>

    fun observeAllQuestions(): Flow<List<QuestionEntity>>

    fun observeReviewQuestions(): Flow<List<ReviewQuestionEntity>>
    suspend fun deleteReviewQuestion(game: String, questionId: Int)

}

class QuestionLocalDataSourceImpl @Inject constructor(
    val dao: QuestionDao
) : QuestionLocalDataSource {
    override suspend fun storeQuestions(questions: List<QuestionEntity>) {
        withContext(Dispatchers.IO) {

            dao.storeQuestions(questions)
        }
    }

    override suspend fun storeResults(results: GameResultEntity) {
        withContext(Dispatchers.IO) {
            dao.storeResults(results)
        }
    }

    override suspend fun storeXp(xp: XpEntity) {
        withContext(Dispatchers.IO) {
            dao.storeXp(xp)
        }
    }

    override fun observeQuestions(
        unitId: Int,
        difficulty: Int
    ): Flow<List<QuestionEntity>> {
        return dao.observeQuestions(
            unitId = unitId,
            difficulty = difficulty
        )
    }

    override suspend fun storeReviewQuestion(reviewQuestion: ReviewQuestionEntity) {
        withContext(Dispatchers.IO) {
            dao.storeReviewQuestion(reviewQuestion)
        }
    }

    override fun observeReviewQuestionsCount(): Flow<Int> {
        return dao.observeReviewQuestionsCount()
    }

    override fun observeAllQuestions(): Flow<List<QuestionEntity>> {
        return dao.observeAllQuestions()
    }

    override fun observeReviewQuestions(): Flow<List<ReviewQuestionEntity>> {
        return dao.observeReviewQuestions()
    }

    override suspend fun deleteReviewQuestion(game: String, questionId: Int) {
        withContext(Dispatchers.IO) {
            dao.deleteReviewQuestion(game = game, questionId = questionId)
        }
    }
}
