package com.lkountoura.chemiq.viewmodel

import android.os.SystemClock
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.lkountoura.chemiq.data.dto.QuestionDTO
import com.lkountoura.chemiq.data.dto.ReviewQuestionDTO
import com.lkountoura.chemiq.feedback.GameFeedback
import com.lkountoura.chemiq.navigation.routes.Question
import com.lkountoura.chemiq.provider.QuestionScreenProvider
import com.lkountoura.chemiq.ui.state.QuestionScreenState
import com.lkountoura.chemiq.usecase.questionsUseCase.FetchQuestionsUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.ObserveAllQuestionsUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.ObserveQuestionsUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.ObserveReviewQuestionsUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreResultsUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreReviewAnswerUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreWrongAnswerUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreXpUseCase
import com.lkountoura.chemiq.viewmodel.helpers.QuizAttempt
import com.lkountoura.chemiq.viewmodel.helpers.ScreenDwellAccumulator
import com.lkountoura.chemiq.xp.XpRules
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface QuestionNavigation {
    data object Back : QuestionNavigation
    data object End : QuestionNavigation
}


@HiltViewModel
class QuestionScreenViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    val provider: QuestionScreenProvider,
    val fetchQuestionsUseCase: FetchQuestionsUseCase,
    val observeQuestionsUseCase: ObserveQuestionsUseCase,
    val storeWrongAnswerUseCase: StoreWrongAnswerUseCase,
    val storeResultsUseCase: StoreResultsUseCase,
    val storeXpUseCase: StoreXpUseCase,
    val observeAllQuestionsUseCase: ObserveAllQuestionsUseCase,
    val observeReviewQuestionsUseCase: ObserveReviewQuestionsUseCase,
    val storeReviewAnswerUseCase: StoreReviewAnswerUseCase,
    val gameFeedback: GameFeedback,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<Question>()
    private val difficulty = route.difficulty.toIntOrNull() ?: 2
    private val _navigation = Channel<QuestionNavigation>()
    val navigation = _navigation.receiveAsFlow()
    private val dwell = ScreenDwellAccumulator(
        initialMs = savedStateHandle.get<Long>(KEY_DWELL_MS) ?: 0L
    )

    private var _uiState: MutableStateFlow<QuestionScreenState> =
        MutableStateFlow<QuestionScreenState>(provider.provideLoading())
    val uiState: MutableStateFlow<QuestionScreenState>
        get() = _uiState

    private var attempt: QuizAttempt? = null

    private var reviewQuestions: List<ReviewQuestionDTO> = emptyList()

    init {
        fetchQuestions()
    }

    fun fetchQuestions() {
        viewModelScope.launch {
            fetchQuestionsUseCase.execute()
            loadAttempt()
        }
    }

    private suspend fun loadAttempt() {
        var pool: List<QuestionDTO>
        var size = QUIZ_SIZE

        if (route.isReview) {
            pool = loadReviewPool()
            size = pool.size
        } else {
            pool = observeQuestionsUseCase.execute(
                unitId = route.topicId,
                difficulty = difficulty
            ).first()
        }

        val loadedAttempt = QuizAttempt.restore(
            pool = pool,
            questionIds = savedStateHandle[KEY_QUESTION_IDS],
            currentIndex = savedStateHandle[KEY_CURRENT_INDEX],
            selectedOptions = savedStateHandle[KEY_SELECTED_OPTIONS]
        ) ?: QuizAttempt.draw(pool = pool, size = size)

        if (loadedAttempt.questions.isEmpty()) {
            _uiState.update { provider.provideEmpty() }
            return
        }

        updateAttempt(loadedAttempt)
    }


    private suspend fun loadReviewPool(): List<QuestionDTO> {
        val allQuestions = observeAllQuestionsUseCase.execute().first()
        reviewQuestions = observeReviewQuestionsUseCase.execute().first()

        val pool = mutableListOf<QuestionDTO>()

        for (question in allQuestions) {
            for (reviewQuestion in reviewQuestions) {
                if (reviewQuestion.game == "quiz" &&
                    reviewQuestion.questionId == question.id &&
                    reviewQuestion.isDueToday
                ) {
                    pool.add(question)
                }
            }
        }

        return pool
    }

    private fun findBox(questionId: Int): Int {
        for (reviewQuestion in reviewQuestions) {
            if (reviewQuestion.game == "quiz" && reviewQuestion.questionId == questionId) {
                return reviewQuestion.box
            }
        }
        return 1
    }

    fun onScreenStarted() {
        if (attempt?.isFinished == true) return
        dwell.onForeground(SystemClock.elapsedRealtime())
    }

    fun onScreenStopped() {
        dwell.onBackground(SystemClock.elapsedRealtime())
        savedStateHandle[KEY_DWELL_MS] = dwell.accumulatedMs
    }

    fun onAnswerPressed(tag: String) {
        val currentAttempt = attempt ?: return
        val option = tag.toIntOrNull() ?: return

        val answeredAttempt = currentAttempt.answer(option)
        if (answeredAttempt == currentAttempt) return

        updateAttempt(answeredAttempt)

        val questionId = answeredAttempt.currentQuestion.id
        val isCorrect = answeredAttempt.isCorrect(answeredAttempt.currentIndex) == true

        viewModelScope.launch {
            if (isCorrect) {
                gameFeedback.playCorrect()
            } else {
                gameFeedback.playWrong()
            }
        }

        if (route.isReview) {
            viewModelScope.launch {
                storeReviewAnswerUseCase.execute(
                    game = "quiz",
                    questionId = questionId,
                    box = findBox(questionId),
                    isCorrect = isCorrect
                )
            }
        } else if (isCorrect == false) {
            viewModelScope.launch {
                storeWrongAnswerUseCase.execute(
                    game = "quiz",
                    questionId = questionId
                )
            }
        }

        if (answeredAttempt.isFinished) {
            finishAttempt(answeredAttempt)
        }

    }

    private fun finishAttempt(finishedAttempt: QuizAttempt) {
        val timeMs = dwell.finish(SystemClock.elapsedRealtime())

        var game = "quiz"
        var unitTitle: String? = route.unitTitle
        var gameDifficulty: Int? = difficulty
        var xp = XpRules.quizTotal(
            correct = finishedAttempt.correctCount,
            total = finishedAttempt.questions.size,
            difficulty = difficulty
        )

        if (route.isReview) {
            game = "review"
            unitTitle = null
            gameDifficulty = null
            xp = XpRules.reviewTotal(correct = finishedAttempt.correctCount)
        }

        viewModelScope.launch {
            storeXpUseCase.execute(xpEarned = xp)
            storeResultsUseCase.execute(
                time = timeMs,
                seri = finishedAttempt.bestStreak,
                correctAnswers = finishedAttempt.correctCount,
                answeredCount = finishedAttempt.questions.size,
                game = game,
                unitTitle = unitTitle,
                difficulty = gameDifficulty
            )
        }
    }

    fun onNextPressed(tag: String) {
        if (tag == "result") {
            navigateToResults()
            return
        }

        val currentAttempt = attempt ?: return

        val nextAttempt = currentAttempt.next()
        if (nextAttempt == currentAttempt) return

        updateAttempt(nextAttempt)
    }

    private fun navigateToResults() {
        viewModelScope.launch {
            _navigation.send(QuestionNavigation.End)
        }
    }

    fun closeQuizPressed() {
        viewModelScope.launch {
            _navigation.send(QuestionNavigation.Back)
        }
    }

    private fun updateAttempt(newAttempt: QuizAttempt) {
        attempt = newAttempt

        savedStateHandle[KEY_QUESTION_IDS] = newAttempt.questions.map { it.id }.toIntArray()
        savedStateHandle[KEY_CURRENT_INDEX] = newAttempt.currentIndex
        savedStateHandle[KEY_SELECTED_OPTIONS] =
            newAttempt.selectedOptions.map { it ?: QuizAttempt.NO_OPTION }.toIntArray()

        _uiState.update {
            provider.provideData(attempt = newAttempt)
        }
    }

    override fun onCleared() {
        super.onCleared()
        gameFeedback.release()
    }

    private companion object {
        const val QUIZ_SIZE = 10
        const val KEY_QUESTION_IDS = "quiz_question_ids"
        const val KEY_CURRENT_INDEX = "quiz_current_index"
        const val KEY_SELECTED_OPTIONS = "quiz_selected_options"
        const val KEY_DWELL_MS = "quiz_dwell_ms"
    }
}
