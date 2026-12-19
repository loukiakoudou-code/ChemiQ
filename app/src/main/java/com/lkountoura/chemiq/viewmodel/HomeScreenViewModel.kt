package com.lkountoura.chemiq.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lkountoura.chemiq.provider.HomeScreenProvider
import com.lkountoura.chemiq.ui.state.HomeScreenState
import com.lkountoura.chemiq.usecase.questionsUseCase.ObserveReviewQuestionsUseCase
import com.lkountoura.chemiq.usecase.resultUseCase.ObserveAllResultsUseCase
import com.lkountoura.chemiq.usecase.resultUseCase.ObserveTotalXpUseCase
import com.lkountoura.chemiq.xp.ProgressCalculator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

interface HomeScreenViewModelActions {
    fun onGameTabPressed(tag: String)
    fun onBottomSheetDismissed()
    fun onDifficultyPressed(tag: String)
    fun onStartPressed()
}

sealed interface HomeNavigation {
    data object ToTopicSelect : HomeNavigation
    data object ToPeriodicTable : HomeNavigation

    data object TimeAttack : HomeNavigation
    data object Matching : HomeNavigation
    data class Balancing(val difficulty: Int) : HomeNavigation
}

@HiltViewModel
class HomeScreenViewModel @Inject constructor(
    private val provider: HomeScreenProvider,
    val observeReviewQuestionsUseCase: ObserveReviewQuestionsUseCase,
    val observeTotalXpUseCase: ObserveTotalXpUseCase,
    val observeAllResultsUseCase: ObserveAllResultsUseCase,
) : ViewModel(), HomeScreenViewModelActions {

    private val _navigation = Channel<HomeNavigation>()
    val navigation = _navigation.receiveAsFlow()

    private var _uiState: MutableStateFlow<HomeScreenState> =
        MutableStateFlow<HomeScreenState>(provider.provideData())
    val uiState: MutableStateFlow<HomeScreenState>
        get() = _uiState

    private var selectedDifficulty = 2

    private var reviewCount = 0
    private var reviewTodayCount = 0
    private var totalXp = 0
    private var streak = 0

    init {
        observeReviewQuestionsCount()
        observeTotalXp()
        observeStreak()
    }

    private fun observeReviewQuestionsCount() {
        viewModelScope.launch {
            observeReviewQuestionsUseCase.execute().collect { reviewQuestions ->
                reviewCount = reviewQuestions.size

                var todayCount = 0
                for (question in reviewQuestions) {
                    if (question.isDueToday) {
                        todayCount = todayCount + 1
                    }
                }
                reviewTodayCount = todayCount

                updateScreen()
            }
        }
    }

    private fun observeTotalXp() {
        viewModelScope.launch {
            observeTotalXpUseCase.execute().collect { xp ->
                totalXp = xp
                updateScreen()
            }
        }
    }

    private fun observeStreak() {
        viewModelScope.launch {
            observeAllResultsUseCase.execute().collect { results ->
                streak = ProgressCalculator.currentStreak(results, ProgressCalculator.today())
                updateScreen()
            }
        }
    }

    private fun updateScreen() {
        _uiState.update { oldState ->
            provider.provideData(
                reviewQuestionsCount = reviewCount,
                reviewTodayCount = reviewTodayCount,
                totalXp = totalXp,
                streak = streak
            ).copy(
                isBottomSheetOpen = oldState.isBottomSheetOpen,
                difficultySheetState = oldState.difficultySheetState
            )
        }
    }

    override fun onGameTabPressed(tag: String) {
        viewModelScope.launch {
            when (tag) {
                "quiz" -> _navigation.send(HomeNavigation.ToTopicSelect)
                "periodic" -> _navigation.send(HomeNavigation.ToPeriodicTable)
                "time_attack" -> _navigation.send(HomeNavigation.TimeAttack)
                "match" -> _navigation.send(HomeNavigation.Matching)
                "balance" -> _uiState.update { oldState ->
                    provider.provideToggleBottomSheet(oldState = oldState)
                }
            }
        }
    }

    override fun onBottomSheetDismissed() {
        _uiState.update { oldState ->
            provider.provideToggleBottomSheet(oldState = oldState)
        }
    }

    override fun onDifficultyPressed(tag: String) {
        selectedDifficulty = tag.toIntOrNull() ?: 2
        _uiState.update { oldState ->
            provider.provideSelectedDifficulty(tag = tag, oldState = oldState)
        }
    }

    override fun onStartPressed() {
        _uiState.update { oldState ->
            provider.provideToggleBottomSheet(oldState = oldState)
        }
        viewModelScope.launch {
            _navigation.send(HomeNavigation.Balancing(difficulty = selectedDifficulty))
        }
    }
}