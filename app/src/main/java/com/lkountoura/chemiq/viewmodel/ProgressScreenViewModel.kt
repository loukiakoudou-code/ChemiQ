package com.lkountoura.chemiq.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lkountoura.chemiq.data.dto.GameResultDTO
import com.lkountoura.chemiq.data.dto.QuizSelectionUnitDTO
import com.lkountoura.chemiq.provider.ProgressScreenProvider
import com.lkountoura.chemiq.ui.state.ProgressScreenState
import com.lkountoura.chemiq.usecase.quizSelectionsUseCase.FetchUnitsUseCase
import com.lkountoura.chemiq.usecase.quizSelectionsUseCase.ObserveUnitsUseCase
import com.lkountoura.chemiq.usecase.resultUseCase.ObserveAllResultsUseCase
import com.lkountoura.chemiq.usecase.resultUseCase.ObserveTotalXpUseCase
import com.lkountoura.chemiq.xp.ProgressCalculator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface ProgressNavigation {
    data object OpenStats : ProgressNavigation
}

@HiltViewModel
class ProgressScreenViewModel @Inject constructor(
    val provider: ProgressScreenProvider,
    val observeAllResultsUseCase: ObserveAllResultsUseCase,
    val observeUnitsUseCase: ObserveUnitsUseCase,
    val fetchUnitsUseCase: FetchUnitsUseCase,
    val observeTotalXpUseCase: ObserveTotalXpUseCase,
) : ViewModel() {

    private val _navigation = Channel<ProgressNavigation>()
    val navigation = _navigation.receiveAsFlow()

    private var _uiState: MutableStateFlow<ProgressScreenState> =
        MutableStateFlow<ProgressScreenState>(provider.provideEmpty())
    val uiState: MutableStateFlow<ProgressScreenState>
        get() = _uiState

    private var results = listOf<GameResultDTO>()
    private var units = listOf<QuizSelectionUnitDTO>()
    private var totalXp = 0

    init {
        observeResults()
        observeUnits()
        observeTotalXp()
        fetchUnits()
    }

    private fun observeResults() {
        viewModelScope.launch {
            observeAllResultsUseCase.execute().collect { newResults ->
                results = newResults
                updateScreen()
            }
        }
    }

    private fun observeUnits() {
        viewModelScope.launch {
            observeUnitsUseCase.execute().collect { newUnits ->
                units = newUnits
                updateScreen()
            }
        }
    }

    private fun observeTotalXp() {
        viewModelScope.launch {
            observeTotalXpUseCase.execute().collect { newTotalXp ->
                totalXp = newTotalXp
                updateScreen()
            }
        }
    }

    private fun fetchUnits() {
        viewModelScope.launch {
            fetchUnitsUseCase.execute()
        }
    }

    private fun updateScreen() {
        _uiState.value = provider.provideData(
            results = results,
            units = units,
            totalXp = totalXp,
            today = ProgressCalculator.today()
        )
    }

    fun onStatsPressed() {
        viewModelScope.launch {
            _navigation.send(ProgressNavigation.OpenStats)
        }
    }
}