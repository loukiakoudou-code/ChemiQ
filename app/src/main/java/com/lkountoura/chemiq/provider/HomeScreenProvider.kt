package com.lkountoura.chemiq.provider

import androidx.compose.ui.graphics.Color
import com.lkountoura.chemiq.R
import com.lkountoura.chemiq.ui.component.balancePage.DifficultySheetState
import com.lkountoura.chemiq.ui.component.balancePage.LevelInfoCardState
import com.lkountoura.chemiq.ui.component.common.ButtonLayout
import com.lkountoura.chemiq.ui.component.common.ButtonState
import com.lkountoura.chemiq.ui.component.homePage.GamePanelState
import com.lkountoura.chemiq.ui.component.homePage.GameTabState
import com.lkountoura.chemiq.ui.component.homePage.HeaderState
import com.lkountoura.chemiq.ui.component.homePage.HomeLevelCardState
import com.lkountoura.chemiq.ui.component.homePage.ReviewBannerState
import com.lkountoura.chemiq.ui.component.unitSelectionPage.DifficultyBoxState
import com.lkountoura.chemiq.ui.component.unitSelectionPage.DifficultyPanelState
import com.lkountoura.chemiq.ui.state.HomeScreenState
import com.lkountoura.chemiq.xp.Levels
import javax.inject.Inject

class HomeScreenProvider @Inject constructor() {

    fun provideData(
        reviewQuestionsCount: Int = 0,
        reviewTodayCount: Int = 0,
        totalXp: Int = 0,
        streak: Int = 0
    ): HomeScreenState.Data {

        val quiz = GameTabState(tag = "quiz").setGameState(
            title = "Quiz",
            description = "10 ερωτήσεις ανά ενότητα",
            boxColor = Color(0xFFEEEAFE),
            iconColor = Color(0xFF5B3DF5),
            icon = R.drawable.ic_flask,
        )

        val timeAttack = GameTabState(tag = "time_attack").setGameState(
            title = "Time Attack",
            description = "60 δευτερόλεπτα",
            boxColor = Color(0xFFFFEDDF),
            iconColor = Color(0xFFF97316),
            icon = R.drawable.ic_timer,
        )

        val periodic = GameTabState(tag = "periodic").setGameState(
            title = "Περιοδικός Πίνακας",
            description = "Στοιχεία Z = 1–36",
            boxColor = Color(0xFFDDF6F4),
            iconColor = Color(0xFF0EA5A0),
            icon = R.drawable.ic_periodic,
        )

        val balance = GameTabState(tag = "balance").setGameState(
            title = "Ισοστάθμιση",
            description = "Συντελεστές εξισώσεων",
            boxColor = Color(0xFFE3EEFE),
            iconColor = Color(0xFF2F7BF6),
            icon = R.drawable.ic_scale,
        )

        val match = GameTabState(tag = "match").setGameState(
            title = "Αντιστοίχιση",
            description = "Ονόματα και χημικοί τύποι",
            boxColor = Color(0xFFFDE7F0),
            iconColor = Color(0xFFE8478B),
            icon = R.drawable.ic_link,
        )
        var seriDaysText = "$streak μέρες"
        if (streak == 1) {
            seriDaysText = "1 μέρα"
        }

        var helpText = "Καλώς ήρθες πίσω!"
        if (streak == 0) {
            helpText = "Ξεκίνα ένα νέο σερί σήμερα!"
        }

        return HomeScreenState.Data(
            headerState = HeaderState(
                text = "Χημεία Α' Λυκείου",
                helpText = helpText,
                seriDays = seriDaysText
            ),
            levelCardState = provideLevelCardState(totalXp),
            gamePanelState = GamePanelState(
                gameTabs = listOf(quiz, timeAttack, periodic, balance, match),
                text = "Παιχνίδια",
                helpText = "5 τρόποι εξάσκησης"
            ),
            reviewBannerState = provideReviewBannerState(reviewQuestionsCount, reviewTodayCount),
            isBottomSheetOpen = false,
            difficultySheetState = provideDifficultySheetState(difficulty = 2)
        )
    }

    fun provideToggleBottomSheet(oldState: HomeScreenState): HomeScreenState.Data {
        val data = oldState as HomeScreenState.Data
        return data.copy(
            isBottomSheetOpen = !data.isBottomSheetOpen
        )
    }

    fun provideSelectedDifficulty(tag: String, oldState: HomeScreenState): HomeScreenState.Data {
        val data = oldState as HomeScreenState.Data
        val difficulty = tag.toIntOrNull() ?: 2
        return data.copy(
            difficultySheetState = provideDifficultySheetState(difficulty = difficulty)
        )
    }

    fun provideDifficultySheetState(difficulty: Int): DifficultySheetState {
        val easy = DifficultyBoxState(tag = "1").setDifficultyBoxState(
            text = "Εύκολο",
            isSelected = difficulty == 1
        )
        val medium = DifficultyBoxState(tag = "2").setDifficultyBoxState(
            text = "Μέτριο",
            isSelected = difficulty == 2
        )
        val hard = DifficultyBoxState(tag = "3").setDifficultyBoxState(
            text = "Δύσκολο",
            isSelected = difficulty == 3
        )
        val levelInfoCardState = when (difficulty) {
            1 -> LevelInfoCardState(
                title = "Εύκολο",
                xpText = "10 XP ανά εξίσωση",
                bullets = listOf(
                    "Απλές εξισώσεις, με λίγα στοιχεία και μικρούς συντελεστές",
                    "Ο πίνακας ατόμων ενημερώνεται σε κάθε αλλαγή"
                )
            )

            3 -> LevelInfoCardState(
                title = "Δύσκολο",
                xpText = "30 XP ανά εξίσωση",
                bullets = listOf(
                    "Οι πιο σύνθετες εξισώσεις, με πολλά στοιχεία και μεγάλους συντελεστές",
                    "Ο πίνακας ατόμων εμφανίζεται μόνο όταν πατήσεις «Έλεγχος»"
                )
            )

            else -> LevelInfoCardState(
                title = "Μέτριο",
                xpText = "20 XP ανά εξίσωση",
                bullets = listOf(
                    "Πιο σύνθετες εξισώσεις, με περισσότερα στοιχεία και μεγαλύτερους συντελεστές",
                    "Ο πίνακας ατόμων ενημερώνεται σε κάθε αλλαγή, όπως στο εύκολο"
                )
            )
        }
        return DifficultySheetState(
            title = "Ισοστάθμιση",
            subtitle = "Διάλεξε δυσκολία για να ξεκινήσεις",
            difficultyPanelState = DifficultyPanelState(
                difficultyBoxes = listOf(easy, medium, hard)
            ),
            levelInfoCardState = levelInfoCardState,
            buttonState = ButtonState(
                tag = "start",
                _mainButtonText = "Ξεκίνα",
                _buttonLayout = ButtonLayout.ONE_BUTTON
            )
        )
    }


    private fun provideReviewBannerState(
        reviewQuestionsCount: Int,
        reviewTodayCount: Int
    ): ReviewBannerState? {
        if (reviewQuestionsCount <= 0) return null

        val title = if (reviewQuestionsCount == 1) {
            "1 ερώτηση περιμένει"
        } else {
            "$reviewQuestionsCount ερωτήσεις περιμένουν"
        }

        return ReviewBannerState(
            title = title,
            description = "Επανάληψη λαθών ($reviewTodayCount για σήμερα)"
        )
    }

    private fun provideLevelCardState(totalXp: Int): HomeLevelCardState {
        val level = Levels.levelFor(totalXp)
        val nextLevelXp = Levels.startOf(level + 1)
        val remaining = nextLevelXp - totalXp

        return HomeLevelCardState(
            level = level.toString(),
            title = "Επίπεδο $level",
            subtitle = "Ακόμα $remaining XP για το Επίπεδο ${level + 1}",
            xpText = "$totalXp / $nextLevelXp XP",
            progress = Levels.progressInLevel(totalXp)
        )
    }
}