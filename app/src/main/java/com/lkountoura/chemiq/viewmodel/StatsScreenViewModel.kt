package com.lkountoura.chemiq.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lkountoura.chemiq.provider.StatsScreenProvider
import com.lkountoura.chemiq.ui.state.StatsScreenState
import com.lkountoura.chemiq.usecase.resultUseCase.ObserveAllResultsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface StatsNavigation {
    data object Back : StatsNavigation
}

@HiltViewModel
class StatsScreenViewModel @Inject constructor(
    val provider: StatsScreenProvider,
    val observeAllResultsUseCase: ObserveAllResultsUseCase,
) : ViewModel() {

    private val _navigation = Channel<StatsNavigation>()
    val navigation = _navigation.receiveAsFlow()

    private var _uiState: MutableStateFlow<StatsScreenState> =
        MutableStateFlow<StatsScreenState>(provider.provideEmpty())
    val uiState: MutableStateFlow<StatsScreenState>
        get() = _uiState

    init {
        observeResults()
    }

    private fun observeResults() {
        viewModelScope.launch {
            observeAllResultsUseCase.execute().collect { results ->
                _uiState.value = provider.provideData(results)
            }
        }
    }

    fun onBackPressed() {
        viewModelScope.launch {
            _navigation.send(StatsNavigation.Back)
        }
    }
}