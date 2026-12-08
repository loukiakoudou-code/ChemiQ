package com.lkountoura.chemiq.ui.state

import androidx.compose.runtime.Stable
import com.lkountoura.chemiq.ui.component.common.ButtonState
import com.lkountoura.chemiq.ui.component.reviewPage.LeitnerBoxCardState
import com.lkountoura.chemiq.ui.component.reviewPage.ReviewTodayCardState

@Stable
sealed class ReviewScreenState(
    open val todayCardState: ReviewTodayCardState? = null,
    open val boxStates: List<LeitnerBoxCardState> = emptyList(),
    open val buttonState: ButtonState? = null,
) {
    data class Data(
        override val todayCardState: ReviewTodayCardState,
        override val boxStates: List<LeitnerBoxCardState>,
        override val buttonState: ButtonState?,
    ) : ReviewScreenState(
        todayCardState = todayCardState,
        boxStates = boxStates,
        buttonState = buttonState,
    )

    data object Empty : ReviewScreenState()
}