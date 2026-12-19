package com.lkountoura.chemiq.provider

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.lkountoura.chemiq.R
import com.lkountoura.chemiq.data.dto.GameResultDTO
import com.lkountoura.chemiq.ui.component.common.ChipColor
import com.lkountoura.chemiq.ui.component.common.ChipIcon
import com.lkountoura.chemiq.ui.component.common.NavigationIcon
import com.lkountoura.chemiq.ui.component.common.TopBarNavigationState
import com.lkountoura.chemiq.ui.component.progressPage.GameStatsCardState
import com.lkountoura.chemiq.ui.state.StatsScreenState
import com.lkountoura.chemiq.xp.ProgressCalculator
import javax.inject.Inject

class StatsScreenProvider @Inject constructor() {

    fun provideEmpty(): StatsScreenState = StatsScreenState.Empty

    fun provideData(results: List<GameResultDTO>): StatsScreenState {
        val gameStates = listOf(
            provideGameState(
                results = results,
                game = "quiz",
                title = "Quiz",
                icon = R.drawable.ic_flask,
                color = Color(0xFF5B3DF5),
                backgroundColor = Color(0xFFEEEAFE),
            ),
            provideGameState(
                results = results,
                game = "timeAttack",
                title = "Time Attack",
                icon = R.drawable.ic_timer,
                color = Color(0xFFF97316),
                backgroundColor = Color(0xFFFFEDDF),
            ),
            provideGameState(
                results = results,
                game = "periodic",
                title = "Περιοδικός Πίνακας",
                icon = R.drawable.ic_periodic,
                color = Color(0xFF0EA5A0),
                backgroundColor = Color(0xFFDDF6F4),
            ),
            provideGameState(
                results = results,
                game = "balancing",
                title = "Ισοστάθμιση",
                icon = R.drawable.ic_scale,
                color = Color(0xFF2F7BF6),
                backgroundColor = Color(0xFFE3EEFE),
            ),
            provideGameState(
                results = results,
                game = "matching",
                title = "Αντιστοίχιση",
                icon = R.drawable.ic_link,
                color = Color(0xFFE8478B),
                backgroundColor = Color(0xFFFDE7F0),
            ),
        )

        var totalPlayed = 0
        for (gameState in gameStates) {
            totalPlayed = totalPlayed + gameState.playedText.toInt()
        }

        return StatsScreenState.Data(
            topBarState = TopBarNavigationState(
                navigationIcon = NavigationIcon.BACK,
                title = "Στατιστικά ανά παιχνίδι",
                chipText = "$totalPlayed παιχνίδια",
                chipIcon = ChipIcon.FLASK,
                chipColor = ChipColor.PURPLE,
            ),
            gameStates = gameStates,
        )
    }

    private fun provideGameState(
        results: List<GameResultDTO>,
        game: String,
        title: String,
        @DrawableRes icon: Int,
        color: Color,
        backgroundColor: Color,
    ): GameStatsCardState {
        val gameResults = ProgressCalculator.resultsOfGame(results, game)

        var accuracyText = "—"
        val accuracy = ProgressCalculator.accuracy(gameResults)
        if (accuracy != null) {
            accuracyText = "$accuracy%"
        }

        var bestText = "—"
        if (gameResults.isNotEmpty()) {
            if (game == "matching") {
                val mistakes = ProgressCalculator.fewestMistakes(gameResults)
                if (mistakes != null) {
                    bestText = "$mistakes λάθη"
                }
            } else if (game == "quiz") {
                bestText = "${ProgressCalculator.bestCorrect(gameResults)}/10"
            } else {
                bestText = "${ProgressCalculator.bestCorrect(gameResults)} σωστές"
            }
        }

        return GameStatsCardState(
            title = title,
            icon = icon,
            color = color,
            backgroundColor = backgroundColor,
            playedText = "${gameResults.size}",
            accuracyText = accuracyText,
            bestText = bestText,
        )
    }
}