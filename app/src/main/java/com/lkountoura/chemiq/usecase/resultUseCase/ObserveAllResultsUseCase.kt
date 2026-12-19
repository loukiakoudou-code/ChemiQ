package com.lkountoura.chemiq.usecase.resultUseCase

import com.lkountoura.chemiq.data.dto.GameResultDTO
import com.lkountoura.chemiq.data.repository.result.ResultRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface ObserveAllResultsUseCase {
    fun execute(): Flow<List<GameResultDTO>>
}

class ObserveAllResultsUseCaseImpl @Inject constructor(
    val repository: ResultRepository
) : ObserveAllResultsUseCase {
    override fun execute(): Flow<List<GameResultDTO>> {
        return repository.observeAllResults()
    }
}