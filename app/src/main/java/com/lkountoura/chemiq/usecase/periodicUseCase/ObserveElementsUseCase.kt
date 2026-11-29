package com.lkountoura.chemiq.usecase.periodicUseCase

import com.lkountoura.chemiq.data.dto.ElementDTO
import com.lkountoura.chemiq.data.repository.periodic.PeriodicRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface ObserveElementsUseCase {
    fun execute(): Flow<List<ElementDTO>>
}

class ObserveElementsUseCaseImpl @Inject constructor(
    private val repository: PeriodicRepository,
) : ObserveElementsUseCase {
    override fun execute(): Flow<List<ElementDTO>> {
        return repository.observeElements()
    }
}