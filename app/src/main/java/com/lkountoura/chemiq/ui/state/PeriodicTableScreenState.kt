package com.lkountoura.chemiq.ui.state

import androidx.compose.runtime.Stable
import com.lkountoura.chemiq.ui.component.common.ButtonState
import com.lkountoura.chemiq.ui.component.common.TopBarNavigationState
import com.lkountoura.chemiq.ui.component.periodicPage.PeriodicFeedbackState
import com.lkountoura.chemiq.ui.component.periodicPage.PeriodicPromptState
import com.lkountoura.chemiq.ui.component.periodicPage.PeriodicScoreState
import com.lkountoura.chemiq.ui.component.periodicPage.PeriodicTableCardState

@Stable
sealed class PeriodicTableScreenState(
    open val topBarNavigationState: TopBarNavigationState? = null,
    open val promptState: PeriodicPromptState? = null,
    open val tableState: PeriodicTableCardState? = null,
    open val feedbackState: PeriodicFeedbackState? = null,
    open val scoreState: PeriodicScoreState? = null,
    open val buttonState: ButtonState? = null,
) {
    data class Data(
        override val topBarNavigationState: TopBarNavigationState,
        override val promptState: PeriodicPromptState,
        override val tableState: PeriodicTableCardState,
        override val feedbackState: PeriodicFeedbackState?,
        override val scoreState: PeriodicScoreState,
        override val buttonState: ButtonState,
    ) : PeriodicTableScreenState(
        topBarNavigationState = topBarNavigationState,
        promptState = promptState,
        tableState = tableState,
        feedbackState = feedbackState,
        scoreState = scoreState,
        buttonState = buttonState,
    )

    data object Empty : PeriodicTableScreenState()
}