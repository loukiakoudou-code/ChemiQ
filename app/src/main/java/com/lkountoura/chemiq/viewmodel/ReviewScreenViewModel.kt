package com.lkountoura.chemiq.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lkountoura.chemiq.provider.ReviewScreenProvider
import com.lkountoura.chemiq.ui.state.ReviewScreenState
import com.lkountoura.chemiq.usecase.questionsUseCase.ObserveReviewQuestionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface ReviewNavigation {
    data object StartReview : ReviewNavigation
}

@HiltViewModel
class ReviewScreenViewModel @Inject constructor(
    val provider: ReviewScreenProvider,
    val observeReviewQuestionsUseCase: ObserveReviewQuestionsUseCase,
) : ViewModel() {

    private val _navigation = Channel<ReviewNavigation>()
    val navigation = _navigation.receiveAsFlow()

    private var _uiState: MutableStateFlow<ReviewScreenState> =
        MutableStateFlow<ReviewScreenState>(provider.provideEmpty())
    val uiState: MutableStateFlow<ReviewScreenState>
        get() = _uiState

    init {
        observeReviewQuestions()
    }

    private fun observeReviewQuestions() {
        viewModelScope.launch {
            observeReviewQuestionsUseCase.execute().collect { reviewQuestions ->
                _uiState.value = provider.provideData(reviewQuestions = reviewQuestions)
            }
        }
    }

    fun onStartPressed() {
        viewModelScope.launch {
            _navigation.send(ReviewNavigation.StartReview)
        }
    }
}