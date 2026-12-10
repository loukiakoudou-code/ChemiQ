package com.lkountoura.chemiq.usecase.resultUseCase

import com.lkountoura.chemiq.data.repository.result.ResultRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface ObserveTotalXpUseCase {
    fun execute(): Flow<Int>
}

class ObserveTotalXpUseCaseImpl @Inject constructor(
    val repository: ResultRepository
) : ObserveTotalXpUseCase {
    override fun execute(): Flow<Int> {
        return repository.observeTotalXp()
    }
}