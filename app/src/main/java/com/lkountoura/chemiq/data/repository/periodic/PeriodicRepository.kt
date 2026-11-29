package com.lkountoura.chemiq.data.repository.periodic

import com.lkountoura.chemiq.converter.PeriodicConverter
import com.lkountoura.chemiq.converter.dtoConverter.PeriodicDTOConverter
import com.lkountoura.chemiq.data.dto.ElementDTO
import com.lkountoura.chemiq.data.dto.PeriodicQuestionDTO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

interface PeriodicRepository {
    suspend fun fetchPeriodicData()
    fun observeElements(): Flow<List<ElementDTO>>
    fun observePeriodicQuestions(): Flow<List<PeriodicQuestionDTO>>
}

class PeriodicRepositoryImpl @Inject constructor(
    val remoteDataSource: PeriodicRemoteDataSource,
    val localDataSource: PeriodicLocalDataSource,
) : PeriodicRepository {

    override suspend fun fetchPeriodicData() {
        val converter = PeriodicConverter()

        val elementResponses = remoteDataSource.fetchElements()
        localDataSource.storeElements(converter.convertElements(elementResponses))

        val questionResponses = remoteDataSource.fetchPeriodicQuestions()
        localDataSource.storePeriodicQuestions(converter.convertQuestions(questionResponses))
    }

    
    override fun observeElements(): Flow<List<ElementDTO>> {
        val dtoConverter = PeriodicDTOConverter()
        return localDataSource.observeElements()
            .map { entities -> dtoConverter.convertElements(entities) }
    }

    override fun observePeriodicQuestions(): Flow<List<PeriodicQuestionDTO>> {
        val dtoConverter = PeriodicDTOConverter()
        return localDataSource.observePeriodicQuestions()
            .map { entities -> dtoConverter.convertQuestions(entities) }
    }
}
