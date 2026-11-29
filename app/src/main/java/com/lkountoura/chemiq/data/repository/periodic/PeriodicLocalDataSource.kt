package com.lkountoura.chemiq.data.repository.periodic

import com.lkountoura.chemiq.database.dao.PeriodicDao
import com.lkountoura.chemiq.database.entities.ElementEntity
import com.lkountoura.chemiq.database.entities.PeriodicQuestionEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

interface PeriodicLocalDataSource {
    suspend fun storeElements(elements: List<ElementEntity>)
    suspend fun storePeriodicQuestions(questions: List<PeriodicQuestionEntity>)
    fun observeElements(): Flow<List<ElementEntity>>
    fun observePeriodicQuestions(): Flow<List<PeriodicQuestionEntity>>
}

class PeriodicLocalDataSourceImpl @Inject constructor(
    val dao: PeriodicDao
) : PeriodicLocalDataSource {
    override suspend fun storeElements(elements: List<ElementEntity>) {
        withContext(Dispatchers.IO) {
            dao.storeElements(elements)
        }
    }

    override suspend fun storePeriodicQuestions(questions: List<PeriodicQuestionEntity>) {
        withContext(Dispatchers.IO) {
            dao.storePeriodicQuestions(questions)
        }
    }

    override fun observeElements(): Flow<List<ElementEntity>> {
        return dao.observeElements()
    }

    override fun observePeriodicQuestions(): Flow<List<PeriodicQuestionEntity>> {
        return dao.observePeriodicQuestions()
    }
}
