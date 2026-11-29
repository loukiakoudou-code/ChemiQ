package com.lkountoura.chemiq.data.repository.periodic

import android.content.Context
import com.lkountoura.chemiq.data.response.ElementResponse
import com.lkountoura.chemiq.data.response.PeriodicQuestionResponse
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import javax.inject.Inject

interface PeriodicRemoteDataSource {
    suspend fun fetchElements(): List<ElementResponse>
    suspend fun fetchPeriodicQuestions(): List<PeriodicQuestionResponse>
}

class PeriodicRemoteDataSourceImpl @Inject constructor(
    @param:ApplicationContext private val context: Context,
) : PeriodicRemoteDataSource {

    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun fetchElements(): List<ElementResponse> {
        return withContext(Dispatchers.IO) {
            val raw = context.assets.open("elements.json").bufferedReader().use { it.readText() }
            json.decodeFromString<List<ElementResponse>>(raw)
        }
    }

    override suspend fun fetchPeriodicQuestions(): List<PeriodicQuestionResponse> {
        return withContext(Dispatchers.IO) {
            val raw = context.assets.open("periodic_questions.json").bufferedReader()
                .use { it.readText() }
            json.decodeFromString<List<PeriodicQuestionResponse>>(raw)
        }
    }
}
