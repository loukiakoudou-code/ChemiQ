package com.lkountoura.chemiq.navigation.routes

import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object Review

@Serializable
object Progress

@Serializable
object Settings

@Serializable
data class TopicSelect(val game: String)

@Serializable
data class Question(
    val topicId: Int,
    val difficulty: String,
    val unitTitle: String,
    val isReview: Boolean = false
)

@Serializable
object Results

@Serializable
object PeriodicTable

@Serializable
data class Balancing(val difficulty: Int)

@Serializable
object Matching

@Serializable
object Stats

@Serializable
object TimeAttack