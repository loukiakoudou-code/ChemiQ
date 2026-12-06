package com.lkountoura.chemiq.provider

import com.lkountoura.chemiq.data.dto.ElementDTO
import com.lkountoura.chemiq.data.dto.PeriodicQuestionDTO
import com.lkountoura.chemiq.ui.component.common.ButtonLayout
import com.lkountoura.chemiq.ui.component.common.ButtonState
import com.lkountoura.chemiq.ui.component.common.ChipColor
import com.lkountoura.chemiq.ui.component.common.NavigationIcon
import com.lkountoura.chemiq.ui.component.common.TopBarNavigationState
import com.lkountoura.chemiq.ui.component.periodicPage.ElementCategory
import com.lkountoura.chemiq.ui.component.periodicPage.ElementCellState
import com.lkountoura.chemiq.ui.component.periodicPage.ElementCellStatus
import com.lkountoura.chemiq.ui.component.periodicPage.PeriodicFeedbackState
import com.lkountoura.chemiq.ui.component.periodicPage.PeriodicFeedbackStatus
import com.lkountoura.chemiq.ui.component.periodicPage.PeriodicPromptState
import com.lkountoura.chemiq.ui.component.periodicPage.PeriodicScoreState
import com.lkountoura.chemiq.ui.component.periodicPage.PeriodicTableCardState
import com.lkountoura.chemiq.ui.state.PeriodicTableScreenState
import com.lkountoura.chemiq.xp.XpRules
import javax.inject.Inject

class PeriodicTableScreenProvider @Inject constructor() {

    fun provideEmpty(): PeriodicTableScreenState = PeriodicTableScreenState.Empty

    fun provideData(
        elements: List<ElementDTO>,
        question: PeriodicQuestionDTO,
        selectedZ: Int?,
        isHintUsed: Boolean,
        correct: Int,
        wrong: Int,
        number: Int,
        total: Int,
    ): PeriodicTableScreenState {
        val isAnswered = selectedZ != null
        val answer = elements.first { it.z == question.answerZ }

        val rows = mutableListOf<MutableList<ElementCellState?>>()
        for (period in 1..4) {
            val row = mutableListOf<ElementCellState?>()
            for (group in 1..18) {
                row.add(null)
            }
            rows.add(row)
        }


        for (element in elements) {
            rows[element.period - 1][element.group - 1] = ElementCellState(
                tag = element.z.toString(),
                number = element.z.toString(),
                symbol = element.symbol,
                category = provideCategory(element.category),
                status = provideStatus(element, answer, selectedZ, isHintUsed)
            )
        }


        var feedbackState: PeriodicFeedbackState? = null
        if (isAnswered) {
            val info = "${answer.name} (${answer.symbol}) · Z = ${answer.z} · " +
                    "${answer.group}η ομάδα, ${answer.period}η περίοδος"

            if (selectedZ == answer.z) {
                var xp = XpRules.PERIODIC_CORRECT
                if (isHintUsed) {
                    xp = xp - XpRules.PERIODIC_HINT_COST
                }
                feedbackState = PeriodicFeedbackState(
                    status = PeriodicFeedbackStatus.CORRECT,
                    description = info,
                    xpText = "+$xp XP"
                )
            } else {
                feedbackState = PeriodicFeedbackState(
                    status = PeriodicFeedbackStatus.WRONG,
                    description = "Σωστό: $info",
                    xpText = null
                )
            }
        }
        var mainButtonText = "Επόμενο"
        if (number == total) {
            mainButtonText = "Αποτελέσματα"
        }

        return PeriodicTableScreenState.Data(
            topBarNavigationState = TopBarNavigationState(
                navigationIcon = NavigationIcon.BACK,
                title = "Περιοδικός Πίνακας",
                chipText = "$number / $total",
                chipColor = ChipColor.TEAL
            ),
            promptState = PeriodicPromptState(text = question.text),
            tableState = PeriodicTableCardState(
                rows = rows,
                isLocked = isAnswered
            ),
            feedbackState = feedbackState,
            scoreState = PeriodicScoreState(
                correct = correct,
                wrong = wrong,
                number = number,
                total = total
            ),
            buttonState = ButtonState(
                tag = "periodic",
                _mainButtonText = mainButtonText,
                _secondaryButtonText = "Υπόδειξη · −${XpRules.PERIODIC_HINT_COST} XP",
                _buttonLayout = ButtonLayout.TWO_BUTTON_ROW
            )
        )
    }


    private fun provideStatus(
        element: ElementDTO,
        answer: ElementDTO,
        selectedZ: Int?,
        isHintUsed: Boolean,
    ): ElementCellStatus {
        if (selectedZ != null) {
            if (element.z == answer.z) return ElementCellStatus.CORRECT
            if (element.z == selectedZ) return ElementCellStatus.WRONG
            return ElementCellStatus.DEFAULT
        }
        if (isHintUsed && element.period != answer.period) {
            return ElementCellStatus.DIMMED
        }
        return ElementCellStatus.DEFAULT
    }

    private fun provideCategory(category: String): ElementCategory {
        return when (category) {
            "alkali" -> ElementCategory.ALKALI
            "alkaline" -> ElementCategory.ALKALINE
            "transition" -> ElementCategory.TRANSITION
            "post-transition" -> ElementCategory.POST_TRANSITION
            "metalloid" -> ElementCategory.METALLOID
            "halogen" -> ElementCategory.HALOGEN
            "noble-gas" -> ElementCategory.NOBLE_GAS
            else -> ElementCategory.NONMETAL
        }
    }
}