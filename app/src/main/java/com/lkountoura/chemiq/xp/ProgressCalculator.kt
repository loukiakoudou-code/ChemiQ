package com.lkountoura.chemiq.xp

import com.lkountoura.chemiq.data.dto.GameResultDTO
import java.util.TimeZone

object ProgressCalculator {

    fun today(): Long {
        val now = System.currentTimeMillis()
        val offset = TimeZone.getDefault().getOffset(now)
        return (now + offset) / 86_400_000
    }

    fun currentStreak(results: List<GameResultDTO>, today: Long): Int {
        val playedDays = mutableSetOf<Long>()
        for (result in results) {
            playedDays.add(result.playedDay)
        }

        var day = today
        if (playedDays.contains(today) == false) {
            day = today - 1
        }

        var streak = 0
        while (playedDays.contains(day)) {
            streak = streak + 1
            day = day - 1
        }
        return streak
    }

    fun bestStreak(results: List<GameResultDTO>): Int {
        val days = mutableListOf<Long>()
        for (result in results) {
            days.add(result.playedDay)
        }
        val sortedDays = days.distinct().sorted()

        var best = 0
        var current = 0
        var previousDay: Long = -10

        for (day in sortedDays) {
            if (day == previousDay + 1) {
                current = current + 1
            } else {
                current = 1
            }
            if (current > best) {
                best = current
            }
            previousDay = day
        }
        return best
    }

    fun accuracy(results: List<GameResultDTO>): Int? {
        var correct = 0
        var answered = 0

        for (result in results) {
            val count = result.answeredCount
            if (count != null) {
                correct = correct + result.correctAnswers
                answered = answered + count
            }
        }

        if (answered == 0) {
            return null
        }
        return correct * 100 / answered
    }

    fun unitAccuracy(results: List<GameResultDTO>, unitTitle: String): Int? {
        val unitResults = mutableListOf<GameResultDTO>()

        for (result in results) {
            if (result.game == "quiz" && result.unitTitle == unitTitle) {
                unitResults.add(result)
            }
        }

        return accuracy(unitResults)
    }

    fun hasPerfectQuiz(results: List<GameResultDTO>): Boolean {
        for (result in results) {
            if (result.game == "quiz" && result.correctAnswers == 10 && result.answeredCount == 10) {
                return true
            }
        }
        return false
    }

    fun playedAllGames(results: List<GameResultDTO>): Boolean {
        val playedGames = mutableSetOf<String>()

        for (result in results) {
            playedGames.add(result.game)
        }

        return playedGames.containsAll(
            listOf("quiz", "timeAttack", "periodic", "balancing", "matching")
        )
    }

    fun resultsOfGame(results: List<GameResultDTO>, game: String): List<GameResultDTO> {
        val gameResults = mutableListOf<GameResultDTO>()

        for (result in results) {
            if (result.game == game) {
                gameResults.add(result)
            }
        }

        return gameResults
    }

    fun bestCorrect(results: List<GameResultDTO>): Int {
        var best = 0

        for (result in results) {
            if (result.correctAnswers > best) {
                best = result.correctAnswers
            }
        }

        return best
    }

    fun fewestMistakes(results: List<GameResultDTO>): Int? {
        var fewest: Int? = null

        for (result in results) {
            val answered = result.answeredCount
            if (answered != null) {
                val mistakes = answered - result.correctAnswers
                val currentFewest = fewest
                if (currentFewest == null || mistakes < currentFewest) {
                    fewest = mistakes
                }
            }
        }

        return fewest
    }
}