package com.lkountoura.chemiq.ui.state

import androidx.compose.runtime.Stable
import com.lkountoura.chemiq.ui.component.common.TopBarNavigationState
import com.lkountoura.chemiq.ui.component.progressPage.GameStatsCardState

@Stable
sealed class StatsScreenState(
    open val topBarState: TopBarNavigationState? = null,
    open val gameStates: List<GameStatsCardState> = emptyList(),
) {
    data class Data(
        override val topBarState: TopBarNavigationState,
        override val gameStates: List<GameStatsCardState>,
    ) : StatsScreenState(
        topBarState = topBarState,
        gameStates = gameStates,
    )

    data object Empty : StatsScreenState()
}