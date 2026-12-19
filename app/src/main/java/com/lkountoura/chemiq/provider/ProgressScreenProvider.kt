package com.lkountoura.chemiq.provider

import com.lkountoura.chemiq.R
import com.lkountoura.chemiq.data.dto.GameResultDTO
import com.lkountoura.chemiq.data.dto.QuizSelectionUnitDTO
import com.lkountoura.chemiq.ui.component.progressPage.Badge
import com.lkountoura.chemiq.ui.component.progressPage.BadgeItemState
import com.lkountoura.chemiq.ui.component.progressPage.ProgressLevelCardState
import com.lkountoura.chemiq.ui.component.progressPage.TopicProgressRowState
import com.lkountoura.chemiq.ui.component.settingsPage.SettingsActionRowState
import com.lkountoura.chemiq.ui.state.ProgressScreenState
import com.lkountoura.chemiq.xp.Levels
import com.lkountoura.chemiq.xp.ProgressCalculator
import javax.inject.Inject

class ProgressScreenProvider @Inject constructor() {

    fun provideEmpty(): ProgressScreenState = ProgressScreenState.Empty

    fun provideData(
        results: List<GameResultDTO>,
        units: List<QuizSelectionUnitDTO>,
        totalXp: Int,
        today: Long,
    ): ProgressScreenState {
        val badgeStates = provideBadgeStates(results, totalXp)

        var unlocked = 0
        for (badgeState in badgeStates) {
            if (badgeState.isUnlocked) {
                unlocked = unlocked + 1
            }
        }

        return ProgressScreenState.Data(
            levelCardState = provideLevelCardState(results, totalXp, today),
            topicStates = provideTopicStates(results, units),
            badgeStates = badgeStates,
            badgesCountText = "$unlocked από ${badgeStates.size}",
            statsRowState = SettingsActionRowState(
                tag = TAG_STATS,
                title = "Στατιστικά ανά παιχνίδι",
                icon = R.drawable.ic_progress
            )
        )
    }

    private fun provideLevelCardState(
        results: List<GameResultDTO>,
        totalXp: Int,
        today: Long,
    ): ProgressLevelCardState {
        val level = Levels.levelFor(totalXp)
        val nextLevelXp = Levels.startOf(level + 1)
        val remaining = nextLevelXp - totalXp

        val streak = ProgressCalculator.currentStreak(results, today)
        var streakText = "$streak μέρες σερί"
        if (streak == 1) {
            streakText = "1 μέρα σερί"
        }

        val accuracy = ProgressCalculator.accuracy(results)
        var accuracyText = "— ακρίβεια"
        if (accuracy != null) {
            accuracyText = "$accuracy% ακρίβεια"
        }

        return ProgressLevelCardState(
            level = level,
            title = "Επίπεδο $level",
            subtitle = "$totalXp / $nextLevelXp XP · ακόμα $remaining για το ${level + 1}",
            progress = Levels.progressInLevel(totalXp),
            streakText = streakText,
            accuracyText = accuracyText
        )
    }

    private fun provideTopicStates(
        results: List<GameResultDTO>,
        units: List<QuizSelectionUnitDTO>,
    ): List<TopicProgressRowState> {
        val topicStates = mutableListOf<TopicProgressRowState>()

        for (unit in units.sortedBy { it.sortOrder }) {
            val percent = ProgressCalculator.unitAccuracy(results, unit.title)
            topicStates.add(
                TopicProgressRowState(
                    title = unit.title,
                    percent = percent
                )
            )
        }

        return topicStates
    }

    private fun provideBadgeStates(
        results: List<GameResultDTO>,
        totalXp: Int,
    ): List<BadgeItemState> {
        val badgeStates = mutableListOf<BadgeItemState>()

        for (badge in Badge.entries) {
            var isUnlocked = false

            if (badge == Badge.FIRST_STEP) {
                isUnlocked = results.isNotEmpty()
            }
            if (badge == Badge.STREAK_3) {
                isUnlocked = ProgressCalculator.bestStreak(results) >= 3
            }
            if (badge == Badge.PERFECT_QUIZ) {
                isUnlocked = ProgressCalculator.hasPerfectQuiz(results)
            }
            if (badge == Badge.LEVEL_5) {
                isUnlocked = Levels.levelFor(totalXp) >= 5
            }
            if (badge == Badge.EXPLORER) {
                isUnlocked = ProgressCalculator.playedAllGames(results)
            }
            if (badge == Badge.XP_500) {
                isUnlocked = totalXp >= 500
            }

            badgeStates.add(
                BadgeItemState(
                    badge = badge,
                    isUnlocked = isUnlocked
                )
            )
        }

        return badgeStates
    }

    companion object {
        const val TAG_STATS = "stats"
    }
}