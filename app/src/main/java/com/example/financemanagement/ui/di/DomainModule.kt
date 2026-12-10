package com.example.financemanagement.ui.di

import com.example.domain.ui.feature.accounts.interactor.AccountsInteractor
import com.example.domain.ui.feature.accounts.repository.AccountsRepository
import com.example.domain.ui.feature.analytics.interactor.AnalyticsInteractor
import com.example.domain.ui.feature.analytics.repository.AnalyticsRepository
import com.example.domain.ui.feature.auth.interactor.AuthInteractor
import com.example.domain.ui.feature.auth.repository.AuthRepository
import com.example.domain.ui.feature.calendar.interactor.CalendarInteractor
import com.example.domain.ui.feature.calendar.repository.CalendarRepository
import com.example.domain.ui.feature.categories.interactor.CategoriesInteractor
import com.example.domain.ui.feature.categories.repository.CategoriesRepository
import com.example.domain.ui.feature.goals.interactor.GoalsInteractor
import com.example.domain.ui.feature.goals.repository.GoalsRepository
import com.example.domain.ui.feature.notifications.interactor.NotificationsInteractor
import com.example.domain.ui.feature.notifications.repository.NotificationsRepository
import com.example.domain.ui.feature.profile.interactor.ProfileInteractor
import com.example.domain.ui.feature.profile.repository.ProfileRepository
import com.example.domain.ui.feature.settings.interactor.SettingsInteractor
import com.example.domain.ui.feature.settings.repository.SettingsRepository
import com.example.domain.ui.feature.support.interactor.SupportInteractor
import com.example.domain.ui.feature.support.repository.SupportRepository
import com.example.domain.ui.feature.transactions.interactor.TransactionsInteractor
import com.example.domain.ui.feature.transactions.repository.TransactionsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@InstallIn(ViewModelComponent::class)
@Module
class DomainModule {

    @Provides
    fun providesAuthInteractor(
        authRepository: AuthRepository
    ): AuthInteractor = AuthInteractor(authRepository)

    @Provides
    fun providesAccountInteractor(
        accountsRepository: AccountsRepository
    ): AccountsInteractor = AccountsInteractor(accountsRepository)

    @Provides
    fun providesAnalyticsInteractor(
        analyticsRepository: AnalyticsRepository
    ): AnalyticsInteractor = AnalyticsInteractor(analyticsRepository)

    @Provides
    fun providesCalendarInteractor(
        calendarRepository: CalendarRepository
    ): CalendarInteractor = CalendarInteractor(calendarRepository)

    @Provides
    fun providesCategoriesInteractor(
        categoriesRepository: CategoriesRepository
    ): CategoriesInteractor = CategoriesInteractor(categoriesRepository)

    @Provides
    fun providesGoalsInteractor(
        goalsRepository: GoalsRepository
    ): GoalsInteractor = GoalsInteractor(goalsRepository)

    @Provides
    fun providesNotificationsInteractor(
        notificationsRepository: NotificationsRepository
    ): NotificationsInteractor = NotificationsInteractor(notificationsRepository)

    @Provides
    fun providesProfileInteractor(
        profileRepository: ProfileRepository
    ): ProfileInteractor = ProfileInteractor(profileRepository)

    @Provides
    fun providesSettingsInteractor(
        settingsRepository: SettingsRepository,
    ): SettingsInteractor = SettingsInteractor(settingsRepository)

    @Provides
    fun providesSupportInteractor(
        supportRepository: SupportRepository
    ): SupportInteractor = SupportInteractor(supportRepository)

    @Provides
    fun providesTransactionsInteractor(
        transactionsRepository: TransactionsRepository
    ): TransactionsInteractor = TransactionsInteractor(transactionsRepository)

}
