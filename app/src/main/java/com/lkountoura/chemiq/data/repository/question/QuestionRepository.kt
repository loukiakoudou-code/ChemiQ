package com.lkountoura.chemiq.data.repository.question

import com.lkountoura.chemiq.converter.QuestionConverter
import com.lkountoura.chemiq.converter.dtoConverter.QuestionDTOConverter
import com.lkountoura.chemiq.converter.dtoConverter.ReviewDTOConverter
import com.lkountoura.chemiq.data.dto.QuestionDTO
import com.lkountoura.chemiq.data.dto.ReviewQuestionDTO
import com.lkountoura.chemiq.database.entities.ReviewQuestionEntity
import com.lkountoura.chemiq.database.entities.XpEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.TimeZone
import javax.inject.Inject

interface QuestionRepository {
    suspend fun fetchQuestions()

    fun observeQuestions(
        unitId: Int,
        difficulty: Int
    ): Flow<List<QuestionDTO>>

    suspend fun storeWrongAnswer(game: String, questionId: Int)

    suspend fun storeResults(
        time: Long?,
        seri: Int,
        correctAnswers: Int,
        game: String,
        unitTitle: String?,
        difficulty: Int? = null,
        answeredCount: Int,

        )

    suspend fun storeXp(xpEarned: Int)

    fun observeReviewQuestionsCount(): Flow<Int>

    fun observeAllQuestions(): Flow<List<QuestionDTO>>
    fun observeReviewQuestions(): Flow<List<ReviewQuestionDTO>>
    suspend fun storeReviewAnswer(game: String, questionId: Int, box: Int, isCorrect: Boolean)
}

class QuestionRepositoryImpl @Inject constructor(
    val remoteDataSource: QuestionRemoteDataSource,
    val localDataSource: QuestionLocalDataSource,
) : QuestionRepository {

    override suspend fun fetchQuestions() {
        val responseList = remoteDataSource.fetchQuestions()

        val converter = QuestionConverter()

        val questionEntitiesList = converter.convert(responseList)

        localDataSource.storeQuestions(questionEntitiesList)
    }

    override fun observeQuestions(
        unitId: Int,
        difficulty: Int
    ): Flow<List<QuestionDTO>> {
        val dtoConverter = QuestionDTOConverter()

        return localDataSource.observeQuestions(
            unitId = unitId,
            difficulty = difficulty
        )
            .map { questions ->
                dtoConverter.convert(listOfQuestionEntities = questions)
            }
    }

    override suspend fun storeWrongAnswer(game: String, questionId: Int) {
        localDataSource.storeReviewQuestion(
            ReviewQuestionEntity(
                game = game,
                questionId = questionId,
                box = 1,
                nextReviewDay = today()
            )
        )
    }

    private fun today(): Long {
        val now = System.currentTimeMillis()
        val offset = TimeZone.getDefault().getOffset(now)
        return (now + offset) / 86_400_000
    }

    override suspend fun storeResults(
        time: Long?,
        seri: Int,
        correctAnswers: Int,
        game: String,
        unitTitle: String?,
        difficulty: Int?,
        answeredCount: Int
    ) {
        val converter = QuestionConverter()

        val gameResultEntity = converter.convert(
            time = time,
            seri = seri,
            correctAnswers = correctAnswers,
            game = game,
            unitTitle = unitTitle,
            difficulty = difficulty,
            answeredCount = answeredCount,
            playedDay = today()
        )

        localDataSource.storeResults(gameResultEntity)
    }

    override suspend fun storeXp(xpEarned: Int) {
        localDataSource.storeXp(XpEntity.build(xpEarned = xpEarned))
    }


    override fun observeReviewQuestionsCount(): Flow<Int> {
        return localDataSource.observeReviewQuestionsCount()
    }


    override fun observeAllQuestions(): Flow<List<QuestionDTO>> {
        val dtoConverter = QuestionDTOConverter()

        return localDataSource.observeAllQuestions().map { questions ->
            dtoConverter.convert(listOfQuestionEntities = questions)
        }
    }

    override fun observeReviewQuestions(): Flow<List<ReviewQuestionDTO>> {
        val dtoConverter = ReviewDTOConverter()
        return localDataSource.observeReviewQuestions()
            .map { reviewQuestions ->
                dtoConverter.convertReviewQuestions(
                    reviewEntities = reviewQuestions,
                    today = today()
                )
            }
    }

    override suspend fun storeReviewAnswer(
        game: String,
        questionId: Int,
        box: Int,
        isCorrect: Boolean
    ) {
        if (isCorrect && box == 3) {
            localDataSource.deleteReviewQuestion(game = game, questionId = questionId)
            return
        }

        var newBox = 1
        var days = 1

        if (isCorrect) {
            newBox = box + 1
            if (newBox == 2) {
                days = 3
            } else {
                days = 7
            }
        }

        localDataSource.storeReviewQuestion(
            ReviewQuestionEntity(
                game = game,
                questionId = questionId,
                box = newBox,
                nextReviewDay = today() + days
            )
        )
    }

}