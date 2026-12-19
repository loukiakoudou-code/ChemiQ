package com.lkountoura.chemiq.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.lkountoura.chemiq.navigation.routes.Balancing
import com.lkountoura.chemiq.navigation.routes.Home
import com.lkountoura.chemiq.navigation.routes.Matching
import com.lkountoura.chemiq.navigation.routes.PeriodicTable
import com.lkountoura.chemiq.navigation.routes.Progress
import com.lkountoura.chemiq.navigation.routes.Question
import com.lkountoura.chemiq.navigation.routes.Results
import com.lkountoura.chemiq.navigation.routes.Review
import com.lkountoura.chemiq.navigation.routes.Settings
import com.lkountoura.chemiq.navigation.routes.Stats
import com.lkountoura.chemiq.navigation.routes.TimeAttack
import com.lkountoura.chemiq.navigation.routes.TopicSelect
import com.lkountoura.chemiq.ui.screen.BalancingScreen
import com.lkountoura.chemiq.ui.screen.Home.HomeScreen
import com.lkountoura.chemiq.ui.screen.MatchingScreen
import com.lkountoura.chemiq.ui.screen.PeriodicTableScreen
import com.lkountoura.chemiq.ui.screen.ProgressScreen
import com.lkountoura.chemiq.ui.screen.QuestionScreen
import com.lkountoura.chemiq.ui.screen.QuizSelectionScreen
import com.lkountoura.chemiq.ui.screen.ResultScreen
import com.lkountoura.chemiq.ui.screen.ReviewScreen
import com.lkountoura.chemiq.ui.screen.SettingsScreen
import com.lkountoura.chemiq.ui.screen.StatsScreen
import com.lkountoura.chemiq.ui.screen.TimeAttackScreen
import com.lkountoura.chemiq.viewmodel.BalancingNavigation
import com.lkountoura.chemiq.viewmodel.HomeNavigation
import com.lkountoura.chemiq.viewmodel.MatchingNavigation
import com.lkountoura.chemiq.viewmodel.PeriodicTableNavigation
import com.lkountoura.chemiq.viewmodel.ProgressNavigation
import com.lkountoura.chemiq.viewmodel.QuestionNavigation
import com.lkountoura.chemiq.viewmodel.ResultNavigation
import com.lkountoura.chemiq.viewmodel.ReviewNavigation
import com.lkountoura.chemiq.viewmodel.StatsNavigation
import com.lkountoura.chemiq.viewmodel.TimeAttackNavigation


@Composable
fun ChemiQNavHost(
    navController: NavHostController,
    modifier: Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Home,
        modifier = modifier
    ) {
        composable<Home> {
            HomeScreen(
                onNavigate = { event ->
                    when (event) {
                        HomeNavigation.ToTopicSelect ->
                            navController.navigate(TopicSelect(game = "quiz"))

                        HomeNavigation.ToPeriodicTable ->
                            navController.navigate(PeriodicTable)

                        HomeNavigation.TimeAttack ->
                            navController.navigate(TimeAttack)

                        HomeNavigation.Matching ->
                            navController.navigate(Matching)

                        is HomeNavigation.Balancing ->
                            navController.navigate(Balancing(difficulty = event.difficulty))
                    }
                }
            )
        }
        composable<Review> {
            ReviewScreen(
                onNavigate = { event ->
                    when (event) {
                        ReviewNavigation.StartReview -> navController.navigate(
                            Question(
                                topicId = 0,
                                difficulty = "0",
                                unitTitle = "Επανάληψη λαθών",
                                isReview = true
                            )
                        )
                    }
                }
            )
        }
        composable<Settings> {
            SettingsScreen()
        }
        composable<Progress> {
            ProgressScreen(
                onNavigate = { event ->
                    if (event == ProgressNavigation.OpenStats) {
                        navController.navigate(Stats)
                    }
                }
            )
        }

        composable<Stats> {
            StatsScreen(
                onNavigate = { event ->
                    if (event == StatsNavigation.Back) {
                        navController.popBackStack()
                    }
                }
            )
        }

        composable<TopicSelect> {
            QuizSelectionScreen(
                onBackPressed = {
                    navController.popBackStack()
                }, onStart = { unitId, difficulty, unitTitle ->
                    navController.navigate(
                        Question(
                            topicId = unitId,
                            difficulty = difficulty,
                            unitTitle = unitTitle
                        )
                    )
                }
            )
        }

        composable<Question> {
            QuestionScreen(
                onNavigate = { event ->
                    when (event) {
                        QuestionNavigation.Back ->
                            navController.popBackStack<Question>(inclusive = true)

                        QuestionNavigation.End ->
                            navController.navigate(Results) {
                                popUpTo<Question> { inclusive = true }
                            }
                    }
                }
            )
        }

        composable<TimeAttack> {
            TimeAttackScreen(
                onNavigate = { event ->
                    when (event) {
                        TimeAttackNavigation.Back ->
                            navController.popBackStack<Home>(inclusive = false)

                        TimeAttackNavigation.End ->
                            navController.navigate(Results) {
                                popUpTo<TimeAttack> { inclusive = true }
                            }
                    }
                }
            )
        }

        composable<Results> {
            ResultScreen(
                onNavigate = { event ->
                    when (event) {
                        ResultNavigation.Home ->
                            navController.navigate(Home) {
                                navController.popBackStack<Home>(inclusive = false)
                            }

                        is ResultNavigation.PlayAgain -> when (event.game) {
                            "timeAttack" -> navController.navigate(TimeAttack) {
                                popUpTo<Results> { inclusive = true }
                            }

                            "matching" -> navController.navigate(Matching) {
                                popUpTo<Results> { inclusive = true }
                            }

                            "balancing" -> navController.popBackStack<Home>(inclusive = false)

                            "periodic" -> navController.navigate(PeriodicTable) {
                                popUpTo<Results> { inclusive = true }
                            }

                            "review" -> navController.navigate(Review) {
                                popUpTo<Home> { inclusive = false }
                            }

                            else -> navController.popBackStack<TopicSelect>(inclusive = false)
                        }

                        ResultNavigation.Review -> navController.navigate(Review) {
                            popUpTo<Home> { inclusive = false }
                        }
                    }
                }
            )
        }
        composable<Matching> {
            MatchingScreen(
                onNavigate = { event ->
                    when (event) {
                        MatchingNavigation.Back ->
                            navController.popBackStack<Home>(inclusive = false)

                        MatchingNavigation.End ->
                            navController.navigate(Results) {
                                popUpTo<Matching> { inclusive = true }
                            }
                    }
                }
            )
        }


        composable<Balancing> {
            BalancingScreen(
                onNavigate = { event ->
                    when (event) {
                        BalancingNavigation.Back ->
                            navController.popBackStack<Home>(inclusive = false)

                        BalancingNavigation.End ->
                            navController.navigate(Results) {
                                popUpTo<Balancing> { inclusive = true }
                            }
                    }
                }
            )
        }
        composable<PeriodicTable> {
            PeriodicTableScreen(
                onNavigate = { event ->
                    when (event) {
                        PeriodicTableNavigation.Back ->
                            navController.popBackStack<Home>(inclusive = false)

                        PeriodicTableNavigation.End ->
                            navController.navigate(Results) {
                                popUpTo<PeriodicTable> { inclusive = true }
                            }
                    }
                }
            )
        }
    }
}

