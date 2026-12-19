package com.lkountoura.chemiq.di


import com.lkountoura.chemiq.data.repository.equation.EquationLocalDataSource
import com.lkountoura.chemiq.data.repository.equation.EquationLocalDataSourceImpl
import com.lkountoura.chemiq.data.repository.equation.EquationRemoteDataSource
import com.lkountoura.chemiq.data.repository.equation.EquationRemoteDataSourceImpl
import com.lkountoura.chemiq.data.repository.equation.EquationRepository
import com.lkountoura.chemiq.data.repository.equation.EquationRepositoryImpl
import com.lkountoura.chemiq.data.repository.match_pair.MatchPairLocalDataSource
import com.lkountoura.chemiq.data.repository.match_pair.MatchPairLocalDataSourceImpl
import com.lkountoura.chemiq.data.repository.match_pair.MatchPairRemoteDataSource
import com.lkountoura.chemiq.data.repository.match_pair.MatchPairRemoteDataSourceImpl
import com.lkountoura.chemiq.data.repository.match_pair.MatchPairRepository
import com.lkountoura.chemiq.data.repository.match_pair.MatchPairRepositoryImpl
import com.lkountoura.chemiq.data.repository.periodic.PeriodicLocalDataSource
import com.lkountoura.chemiq.data.repository.periodic.PeriodicLocalDataSourceImpl
import com.lkountoura.chemiq.data.repository.periodic.PeriodicRemoteDataSource
import com.lkountoura.chemiq.data.repository.periodic.PeriodicRemoteDataSourceImpl
import com.lkountoura.chemiq.data.repository.periodic.PeriodicRepository
import com.lkountoura.chemiq.data.repository.periodic.PeriodicRepositoryImpl
import com.lkountoura.chemiq.data.repository.question.QuestionLocalDataSource
import com.lkountoura.chemiq.data.repository.question.QuestionLocalDataSourceImpl
import com.lkountoura.chemiq.data.repository.question.QuestionRemoteDataSource
import com.lkountoura.chemiq.data.repository.question.QuestionRemoteDataSourceImpl
import com.lkountoura.chemiq.data.repository.question.QuestionRepository
import com.lkountoura.chemiq.data.repository.question.QuestionRepositoryImpl
import com.lkountoura.chemiq.data.repository.quizSelection.QuizSelectionsLocalDataSource
import com.lkountoura.chemiq.data.repository.quizSelection.QuizSelectionsLocalDataSourceImpl
import com.lkountoura.chemiq.data.repository.quizSelection.QuizSelectionsRemoteDataSource
import com.lkountoura.chemiq.data.repository.quizSelection.QuizSelectionsRemoteDataSourceImpl
import com.lkountoura.chemiq.data.repository.quizSelection.QuizSelectionsRepository
import com.lkountoura.chemiq.data.repository.quizSelection.QuizSelectionsRepositoryImpl
import com.lkountoura.chemiq.data.repository.result.ResultLocalDataSource
import com.lkountoura.chemiq.data.repository.result.ResultLocalDataSourceImpl
import com.lkountoura.chemiq.data.repository.result.ResultRepository
import com.lkountoura.chemiq.data.repository.result.ResultRepositoryImpl
import com.lkountoura.chemiq.data.repository.settings.SettingsLocalDataSource
import com.lkountoura.chemiq.data.repository.settings.SettingsLocalDataSourceImpl
import com.lkountoura.chemiq.data.repository.settings.SettingsRepository
import com.lkountoura.chemiq.data.repository.settings.SettingsRepositoryImpl
import com.lkountoura.chemiq.usecase.equationUseCase.CalculateAtomsUseCase
import com.lkountoura.chemiq.usecase.equationUseCase.CalculateAtomsUseCaseImpl
import com.lkountoura.chemiq.usecase.equationUseCase.FetchEquationsUseCase
import com.lkountoura.chemiq.usecase.equationUseCase.FetchEquationsUseCaseImpl
import com.lkountoura.chemiq.usecase.equationUseCase.ObserveEquationsUseCase
import com.lkountoura.chemiq.usecase.equationUseCase.ObserveEquationsUseCaseImpl
import com.lkountoura.chemiq.usecase.matchPairsUseCase.FetchMatchPairsUseCase
import com.lkountoura.chemiq.usecase.matchPairsUseCase.FetchMatchPairsUseCaseImpl
import com.lkountoura.chemiq.usecase.matchPairsUseCase.ObserveMatchPairsUseCase
import com.lkountoura.chemiq.usecase.matchPairsUseCase.ObserveMatchPairsUseCaseImpl
import com.lkountoura.chemiq.usecase.periodicUseCase.FetchPeriodicDataUseCase
import com.lkountoura.chemiq.usecase.periodicUseCase.FetchPeriodicDataUseCaseImpl
import com.lkountoura.chemiq.usecase.periodicUseCase.ObserveElementsUseCase
import com.lkountoura.chemiq.usecase.periodicUseCase.ObserveElementsUseCaseImpl
import com.lkountoura.chemiq.usecase.periodicUseCase.ObservePeriodicQuestionsUseCase
import com.lkountoura.chemiq.usecase.periodicUseCase.ObservePeriodicQuestionsUseCaseImpl
import com.lkountoura.chemiq.usecase.questionsUseCase.FetchQuestionsUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.ObserveAllQuestionsUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.ObserveAllQuestionsUseCaseImpl
import com.lkountoura.chemiq.usecase.questionsUseCase.ObserveQuestionsUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.ObserveQuestionsUseCaseImpl
import com.lkountoura.chemiq.usecase.questionsUseCase.ObserveReviewQuestionsCountUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.ObserveReviewQuestionsCountUseCaseImpl
import com.lkountoura.chemiq.usecase.questionsUseCase.ObserveReviewQuestionsUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.ObserveReviewQuestionsUseCaseImpl
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreQuestionsUseCaseImpl
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreResultsUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreResultsUseCaseImpl
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreReviewAnswerUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreReviewAnswerUseCaseImpl
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreWrongAnswerUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreWrongAnswerUseCaseImpl
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreXpUseCase
import com.lkountoura.chemiq.usecase.questionsUseCase.StoreXpUseCaseImpl
import com.lkountoura.chemiq.usecase.quizSelectionsUseCase.FetchUnitsUseCase
import com.lkountoura.chemiq.usecase.quizSelectionsUseCase.ObserveUnitsUseCase
import com.lkountoura.chemiq.usecase.quizSelectionsUseCase.ObserveUnitsUseCaseImpl
import com.lkountoura.chemiq.usecase.quizSelectionsUseCase.StoreUnitsUseCaseImpl
import com.lkountoura.chemiq.usecase.resultUseCase.GetXpUseCase
import com.lkountoura.chemiq.usecase.resultUseCase.GetXpUseCaseImpl
import com.lkountoura.chemiq.usecase.resultUseCase.ObserveAllResultsUseCase
import com.lkountoura.chemiq.usecase.resultUseCase.ObserveAllResultsUseCaseImpl
import com.lkountoura.chemiq.usecase.resultUseCase.ObserveResultUseCase
import com.lkountoura.chemiq.usecase.resultUseCase.ObserveResultUseCaseImpl
import com.lkountoura.chemiq.usecase.resultUseCase.ObserveTotalXpUseCase
import com.lkountoura.chemiq.usecase.resultUseCase.ObserveTotalXpUseCaseImpl
import com.lkountoura.chemiq.usecase.settingsUseCase.ObserveSettingsUseCase
import com.lkountoura.chemiq.usecase.settingsUseCase.ObserveSettingsUseCaseImpl
import com.lkountoura.chemiq.usecase.settingsUseCase.ResetProgressUseCase
import com.lkountoura.chemiq.usecase.settingsUseCase.ResetProgressUseCaseImpl
import com.lkountoura.chemiq.usecase.settingsUseCase.StoreSettingsUseCase
import com.lkountoura.chemiq.usecase.settingsUseCase.StoreSettingsUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
abstract class FeatureBindsModule {

    @Binds
    @ViewModelScoped
    abstract fun bindFetchUnitsUseCase(
        fetchUnitsUseCaseImpl: StoreUnitsUseCaseImpl
    ): FetchUnitsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindObserveResultUseCase(
        observeResultUseCaseImpl: ObserveResultUseCaseImpl
    ): ObserveResultUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindStoreResultsUseCase(
        storeResultsUseCaseImpl: StoreResultsUseCaseImpl
    ): StoreResultsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindStoreXpUseCase(
        storeXpUseCaseImpl: StoreXpUseCaseImpl
    ): StoreXpUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindGetXpUseCase(
        getXpUseCaseImpl: GetXpUseCaseImpl
    ): GetXpUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindObserveTotalXpUseCase(
        observeTotalXpUseCaseImpl: ObserveTotalXpUseCaseImpl
    ): ObserveTotalXpUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindObserveUnitsUseCase(
        observeUnitsUseCaseImpl: ObserveUnitsUseCaseImpl
    ): ObserveUnitsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindQuizSelectionsRepository(
        quizSelectionsRepositoryImpl: QuizSelectionsRepositoryImpl
    ): QuizSelectionsRepository

    @Binds
    @ViewModelScoped
    abstract fun bindResultRepository(
        resultRepositoryImpl: ResultRepositoryImpl
    ): ResultRepository


    @Binds
    @ViewModelScoped
    abstract fun bindQuizSelectionsRemoteDataSource(
        quizSelectionsRemoteDataSourceImpl: QuizSelectionsRemoteDataSourceImpl
    ): QuizSelectionsRemoteDataSource

    @Binds
    @ViewModelScoped
    abstract fun bindQuizSelectionsLocalDataSource(
        quizSelectionsLocalDataSourceImpl: QuizSelectionsLocalDataSourceImpl
    ): QuizSelectionsLocalDataSource

    @Binds
    @ViewModelScoped
    abstract fun bindObserveResultLocalDataSource(
        resultLocalDataSourceImpl: ResultLocalDataSourceImpl
    ): ResultLocalDataSource

    @Binds
    @ViewModelScoped
    abstract fun bindFetchQuestionsUseCase(
        fetchQuestionsUseCaseImpl: StoreQuestionsUseCaseImpl
    ): FetchQuestionsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindObserveQuestionsUseCase(
        observeQuestionsUseCaseImpl: ObserveQuestionsUseCaseImpl
    ): ObserveQuestionsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindQuestionRepository(
        questionRepositoryImpl: QuestionRepositoryImpl
    ): QuestionRepository

    @Binds
    @ViewModelScoped
    abstract fun bindQuestionRemoteDataSource(
        questionRemoteDataSourceImpl: QuestionRemoteDataSourceImpl
    ): QuestionRemoteDataSource

    @Binds
    @ViewModelScoped
    abstract fun bindQuestionLocalDataSource(
        questionLocalDataSourceImpl: QuestionLocalDataSourceImpl
    ): QuestionLocalDataSource

    @Binds
    @ViewModelScoped
    abstract fun bindStoreWrongAnswerUseCase(
        storeWrongAnswerUseCaseImpl: StoreWrongAnswerUseCaseImpl
    ): StoreWrongAnswerUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindStoreReviewAnswerUseCase(
        storeReviewAnswerUseCaseImpl: StoreReviewAnswerUseCaseImpl
    ): StoreReviewAnswerUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindObserveReviewQuestionsCountUseCase(
        observeReviewQuestionsCountUseCaseImpl: ObserveReviewQuestionsCountUseCaseImpl
    ): ObserveReviewQuestionsCountUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindObserveReviewQuestionsUseCase(
        observeReviewQuestionsUseCaseImpl: ObserveReviewQuestionsUseCaseImpl
    ): ObserveReviewQuestionsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindObserveAllQuestionsUseCase(
        observeAllQuestionsUseCaseImpl: ObserveAllQuestionsUseCaseImpl
    ): ObserveAllQuestionsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindFetchMatchPairsUseCase(
        fetchMatchPairsUseCaseImpl: FetchMatchPairsUseCaseImpl
    ): FetchMatchPairsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindObserveMatchPairsUseCase(
        observeMatchPairsUseCaseImpl: ObserveMatchPairsUseCaseImpl
    ): ObserveMatchPairsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindMatchPairRepository(
        matchPairRepositoryImpl: MatchPairRepositoryImpl
    ): MatchPairRepository

    @Binds
    @ViewModelScoped
    abstract fun bindMatchPairRemoteDataSource(
        matchPairRemoteDataSourceImpl: MatchPairRemoteDataSourceImpl
    ): MatchPairRemoteDataSource

    @Binds
    @ViewModelScoped
    abstract fun bindMatchPairLocalDataSource(
        matchPairLocalDataSourceImpl: MatchPairLocalDataSourceImpl
    ): MatchPairLocalDataSource

    @Binds
    @ViewModelScoped
    abstract fun bindFetchEquationsUseCase(
        fetchEquationsUseCaseImpl: FetchEquationsUseCaseImpl
    ): FetchEquationsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindObserveEquationsUseCase(
        observeEquationsUseCaseImpl: ObserveEquationsUseCaseImpl
    ): ObserveEquationsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindEquationRepository(
        equationRepositoryImpl: EquationRepositoryImpl
    ): EquationRepository

    @Binds
    @ViewModelScoped
    abstract fun bindEquationRemoteDataSource(
        equationRemoteDataSourceImpl: EquationRemoteDataSourceImpl
    ): EquationRemoteDataSource

    @Binds
    @ViewModelScoped
    abstract fun bindEquationLocalDataSource(
        equationLocalDataSourceImpl: EquationLocalDataSourceImpl
    ): EquationLocalDataSource

    @Binds
    @ViewModelScoped
    abstract fun bindCalculateAtomsUseCase(
        calculateAtomsUseCaseImpl: CalculateAtomsUseCaseImpl
    ): CalculateAtomsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindPeriodicRepository(
        periodicRepositoryImpl: PeriodicRepositoryImpl
    ): PeriodicRepository

    @Binds
    @ViewModelScoped
    abstract fun bindPeriodicRemoteDataSource(
        periodicRemoteDataSourceImpl: PeriodicRemoteDataSourceImpl
    ): PeriodicRemoteDataSource

    @Binds
    @ViewModelScoped
    abstract fun bindPeriodicLocalDataSource(
        periodicLocalDataSourceImpl: PeriodicLocalDataSourceImpl
    ): PeriodicLocalDataSource

    @Binds
    @ViewModelScoped
    abstract fun bindFetchPeriodicDataUseCase(
        fetchPeriodicDataUseCaseImpl: FetchPeriodicDataUseCaseImpl
    ): FetchPeriodicDataUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindObserveElementsUseCase(
        observeElementsUseCaseImpl: ObserveElementsUseCaseImpl
    ): ObserveElementsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindObservePeriodicQuestionsUseCase(
        observePeriodicQuestionsUseCaseImpl: ObservePeriodicQuestionsUseCaseImpl
    ): ObservePeriodicQuestionsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindSettingsRepository(
        settingsRepositoryImpl: SettingsRepositoryImpl
    ): SettingsRepository

    @Binds
    @ViewModelScoped
    abstract fun bindSettingsLocalDataSource(
        settingsLocalDataSourceImpl: SettingsLocalDataSourceImpl
    ): SettingsLocalDataSource

    @Binds
    @ViewModelScoped
    abstract fun bindObserveSettingsUseCase(
        observeSettingsUseCaseImpl: ObserveSettingsUseCaseImpl
    ): ObserveSettingsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindStoreSettingsUseCase(
        storeSettingsUseCaseImpl: StoreSettingsUseCaseImpl
    ): StoreSettingsUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindResetProgressUseCase(
        resetProgressUseCaseImpl: ResetProgressUseCaseImpl
    ): ResetProgressUseCase

    @Binds
    @ViewModelScoped
    abstract fun bindObserveAllResultsUseCase(
        observeAllResultsUseCaseImpl: ObserveAllResultsUseCaseImpl
    ): ObserveAllResultsUseCase

}
