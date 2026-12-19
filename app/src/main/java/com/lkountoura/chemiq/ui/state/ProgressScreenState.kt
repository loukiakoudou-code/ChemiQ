package com.lkountoura.chemiq.ui.state

import androidx.compose.runtime.Stable
import com.lkountoura.chemiq.ui.component.progressPage.BadgeItemState
import com.lkountoura.chemiq.ui.component.progressPage.ProgressLevelCardState
import com.lkountoura.chemiq.ui.component.progressPage.TopicProgressRowState
import com.lkountoura.chemiq.ui.component.settingsPage.SettingsActionRowState

@Stable
sealed class ProgressScreenState(
    open val levelCardState: ProgressLevelCardState? = null,
    open val topicStates: List<TopicProgressRowState> = emptyList(),
    open val badgeStates: List<BadgeItemState> = emptyList(),
    open val badgesCountText: String = "",
    open val statsRowState: SettingsActionRowState? = null,
) {
    data class Data(
        override val levelCardState: ProgressLevelCardState,
        override val topicStates: List<TopicProgressRowState>,
        override val badgeStates: List<BadgeItemState>,
        override val badgesCountText: String,
        override val statsRowState: SettingsActionRowState,
    ) : ProgressScreenState(
        levelCardState = levelCardState,
        topicStates = topicStates,
        badgeStates = badgeStates,
        badgesCountText = badgesCountText,
        statsRowState = statsRowState,
    )

    data object Empty : ProgressScreenState()
}