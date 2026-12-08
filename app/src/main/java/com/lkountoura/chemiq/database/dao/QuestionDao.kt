package com.lkountoura.chemiq.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import com.lkountoura.chemiq.database.entities.GameResultEntity
import com.lkountoura.chemiq.database.entities.QuestionEntity
import com.lkountoura.chemiq.database.entities.ReviewQuestionEntity
import com.lkountoura.chemiq.database.entities.XpEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuestionDao {

    @Upsert
    fun storeQuestions(questions: List<QuestionEntity>)

    @Upsert
    fun storeReviewQuestion(reviewQuestion: ReviewQuestionEntity)
    
    @Query("DELETE FROM review_question WHERE game = :game AND questionId = :questionId")
    fun deleteReviewQuestion(game: String, questionId: Int)

    @Upsert
    fun storeResults(results: GameResultEntity)

    @Insert
    fun storeXp(xp: XpEntity)

    @Query("SELECT * FROM question WHERE unitId = :unitId AND difficulty = :difficulty ORDER BY id")
    fun observeQuestions(unitId: Int, difficulty: Int): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM question")
    fun observeAllQuestions(): Flow<List<QuestionEntity>>

    @Query("SELECT COUNT(*) FROM review_question")
    fun observeReviewQuestionsCount(): Flow<Int>

    @Query("SELECT * FROM review_question")
    fun observeReviewQuestions(): Flow<List<ReviewQuestionEntity>>
}