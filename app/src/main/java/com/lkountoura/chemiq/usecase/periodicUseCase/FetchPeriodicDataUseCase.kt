package com.lkountoura.chemiq.usecase.periodicUseCase

import com.lkountoura.chemiq.data.repository.periodic.PeriodicRepository
import javax.inject.Inject

interface FetchPeriodicDataUseCase {
    suspend fun execute()
}

class FetchPeriodicDataUseCaseImpl @Inject constructor(
    private val repository: PeriodicRepository,
) : FetchPeriodicDataUseCase {
    override suspend fun execute() {
        repository.fetchPeriodicData()
    }
}