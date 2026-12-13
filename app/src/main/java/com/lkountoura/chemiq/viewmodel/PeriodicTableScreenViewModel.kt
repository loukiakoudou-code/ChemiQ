package com.lkountoura.chemiq.viewmodel

import android.os.SystemClock
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lkountoura.chemiq.data.dto.ElementDTO
import com.lkountoura.chemiq.data.dto.PeriodicQuestionDTO
import com.lkountoura.chemiq.feedback.GameFeedback
import com.lkountoura.chemiq.provider.PeriodicTableScreenProvider
import com.lkountoura.chemiq.ui.state.PeriodicTableScreenState
import com.lkountoura.chemiq.usecase.periodicUseCase.FetchPeriodicDataUseCase
import com.lkountoura.chemiq.usecase.periodicUseCase.ObserveElementsUseCase
import com.lkountoura.chemiq.usecase.periodicUseCase.ObservePeriodicQuestionsUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreResultsUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreXpUseCase
import com.lkountoura.chemiq.xp.XpRules
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface PeriodicTableNavigation {
    data object Back : PeriodicTableNavigation
    data object End : PeriodicTableNavigation
}

@HiltViewModel
class PeriodicTableScreenViewModel @Inject constructor(
    val provider: PeriodicTableScreenProvider,
    val fetchPeriodicDataUseCase: FetchPeriodicDataUseCase,
    val observeElementsUseCase: ObserveElementsUseCase,
    val observePeriodicQuestionsUseCase: ObservePeriodicQuestionsUseCase,
    val storeXpUseCase: StoreXpUseCase,
    val storeResultsUseCase: StoreResultsUseCase,
    val gameFeedback: GameFeedback,
) : ViewModel() {
    private val _navigation = Channel<PeriodicTableNavigation>()
    val navigation = _navigation.receiveAsFlow()

    private var _uiState: MutableStateFlow<PeriodicTableScreenState> =
        MutableStateFlow<PeriodicTableScreenState>(provider.provideEmpty())
    val uiState: MutableStateFlow<PeriodicTableScreenState>
        get() = _uiState


    private val roundSize = 10
    private var elements: List<ElementDTO> = emptyList()
    private var questions: List<PeriodicQuestionDTO> = emptyList()
    private var currentIndex = 0
    private var selectedZ: Int? = null
    private var isHintUsed = false
    private var correctCount = 0
    private var wrongCount = 0

    private var hintsUsed = 0

    private val startTime = SystemClock.elapsedRealtime()

    init {
        fetchPeriodicData()
    }

    private fun fetchPeriodicData() {
        viewModelScope.launch {
            fetchPeriodicDataUseCase.execute()
            elements = observeElementsUseCase.execute().first()
            val allQuestions = observePeriodicQuestionsUseCase.execute().first()
            questions = allQuestions.shuffled().take(roundSize)

            if (elements.isNotEmpty() && questions.isNotEmpty()) {
                startQuestion()
            }
        }
    }

    private fun startQuestion() {
        selectedZ = null
        isHintUsed = false
        updateScreen()
    }

    private fun updateScreen() {
        _uiState.value = provider.provideData(
            elements = elements,
            question = questions[currentIndex],
            selectedZ = selectedZ,
            isHintUsed = isHintUsed,
            correct = correctCount,
            wrong = wrongCount,
            number = currentIndex + 1,
            total = questions.size
        )
    }

    fun onElementPressed(tag: String) {
        if (selectedZ != null) {
            return
        }
        val z = tag.toInt()
        selectedZ = z
        if (z == questions[currentIndex].answerZ) {
            correctCount = correctCount + 1
            if (isHintUsed) {
                hintsUsed = hintsUsed + 1
            }
            viewModelScope.launch { gameFeedback.playCorrect() }
        } else {
            wrongCount = wrongCount + 1
            viewModelScope.launch { gameFeedback.playWrong() }
        }
        updateScreen()
    }

    fun onHintPressed() {
        if (selectedZ != null) {
            return
        }
        if (isHintUsed) {
            return
        }

        isHintUsed = true
        updateScreen()
    }

    fun onNextPressed() {
        if (selectedZ == null) {
            return
        }

        currentIndex = currentIndex + 1

        if (currentIndex < questions.size) {
            startQuestion()
        } else {
            finishGame()
        }
    }

    private fun finishGame() {
        selectedZ = null
        val time = SystemClock.elapsedRealtime() - startTime
        val xp = XpRules.periodicTotal(correct = correctCount, hintsUsed = hintsUsed)

        viewModelScope.launch {
            storeXpUseCase.execute(xpEarned = xp)
            storeResultsUseCase.execute(
                time = time,
                seri = 0,
                correctAnswers = correctCount,
                game = "periodic",
                unitTitle = null,
                difficulty = null,
                answeredCount = questions.size
            )
            _navigation.send(PeriodicTableNavigation.End)
        }
    }

    fun onBackPressed() {
        viewModelScope.launch {
            _navigation.send(PeriodicTableNavigation.Back)
        }
    }

    override fun onCleared() {
        super.onCleared()
        gameFeedback.release()
    }
}

