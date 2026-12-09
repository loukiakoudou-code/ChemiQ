package com.lkountoura.chemiq.provider

import com.lkountoura.chemiq.data.dto.ReviewQuestionDTO
import com.lkountoura.chemiq.ui.component.common.ButtonLayout
import com.lkountoura.chemiq.ui.component.common.ButtonState
import com.lkountoura.chemiq.ui.component.reviewPage.LeitnerBox
import com.lkountoura.chemiq.ui.component.reviewPage.LeitnerBoxCardState
import com.lkountoura.chemiq.ui.component.reviewPage.ReviewTodayCardState
import com.lkountoura.chemiq.ui.state.ReviewScreenState
import javax.inject.Inject

class ReviewScreenProvider @Inject constructor() {

    fun provideEmpty(): ReviewScreenState = ReviewScreenState.Empty

    fun provideData(reviewQuestions: List<ReviewQuestionDTO>): ReviewScreenState {
        var dueCount = 0
        var box1Count = 0
        var box2Count = 0
        var box3Count = 0
        var box1Due = false
        var box2Due = false
        var box3Due = false

        for (question in reviewQuestions) {
            if (question.isDueToday) {
                dueCount = dueCount + 1
            }

            if (question.box == 1) {
                box1Count = box1Count + 1
                if (question.isDueToday) box1Due = true
            } else if (question.box == 2) {
                box2Count = box2Count + 1
                if (question.isDueToday) box2Due = true
            } else {
                box3Count = box3Count + 1
                if (question.isDueToday) box3Due = true
            }
        }

        val total = reviewQuestions.size

        var label = "ερωτήσεις"
        if (dueCount == 1) {
            label = "ερώτηση"
        }

        var timeText = "Τίποτα για σήμερα"
        if (dueCount > 0) {
            val minutes = (dueCount + 1) / 2
            timeText = "≈ $minutes λεπτά"
        }

        var buttonState: ButtonState? = null
        if (dueCount > 0) {
            buttonState = ButtonState(
                tag = "review",
                _mainButtonText = "Ξεκίνα επανάληψη",
                _buttonLayout = ButtonLayout.ONE_BUTTON
            )
        }

        return ReviewScreenState.Data(
            todayCardState = ReviewTodayCardState(
                count = dueCount.toString(),
                label = label,
                timeText = timeText
            ),
            boxStates = listOf(
                provideBoxState(LeitnerBox.ONE, box1Count, total, box1Due),
                provideBoxState(LeitnerBox.TWO, box2Count, total, box2Due),
                provideBoxState(LeitnerBox.THREE, box3Count, total, box3Due)
            ),
            buttonState = buttonState
        )
    }

    private fun provideBoxState(
        box: LeitnerBox,
        count: Int,
        total: Int,
        isToday: Boolean
    ): LeitnerBoxCardState {
        var progress = 0f
        if (total > 0) {
            progress = count.toFloat() / total
        }

        return LeitnerBoxCardState(
            box = box,
            count = count.toString(),
            progress = progress,
            isToday = isToday
        )
    }
}