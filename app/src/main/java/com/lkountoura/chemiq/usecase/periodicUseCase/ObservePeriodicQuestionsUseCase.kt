package com.lkountoura.chemiq.usecase.periodicUseCase

import com.lkountoura.chemiq.data.dto.PeriodicQuestionDTO
import com.lkountoura.chemiq.data.repository.periodic.PeriodicRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface ObservePeriodicQuestionsUseCase {
    fun execute(): Flow<List<PeriodicQuestionDTO>>
}

class ObservePeriodicQuestionsUseCaseImpl @Inject constructor(
    private val repository: PeriodicRepository,
) : ObservePeriodicQuestionsUseCase {
    override fun execute(): Flow<List<PeriodicQuestionDTO>> {
        return repository.observePeriodicQuestions()
    }
}