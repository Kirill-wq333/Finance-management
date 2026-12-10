package com.example.data.ui.di

import com.example.data.ui.feature.accounts.AccountsRepositoryImpl
import com.example.data.ui.feature.analytics.AnalyticsRepositoryImpl
import com.example.data.ui.feature.auth.AuthRepositoryImpl
import com.example.data.ui.feature.calendar.CalendarRepositoryImpl
import com.example.data.ui.feature.categories.CategoriesRepositoryImpl
import com.example.data.ui.feature.goals.GoalsRepositoryImpl
import com.example.data.ui.feature.notifications.NotificationRepositoryImpl
import com.example.data.ui.feature.profile.ProfileRepositoryImpl
import com.example.data.ui.feature.settings.SettingsRepositoryImpl
import com.example.data.ui.feature.support.SupportRepositoryImpl
import com.example.data.ui.feature.transactions.TransactionsRepositoryImpl
import com.example.domain.ui.feature.accounts.repository.AccountsRepository
import com.example.domain.ui.feature.analytics.repository.AnalyticsRepository
import com.example.domain.ui.feature.auth.repository.AuthRepository
import com.example.domain.ui.feature.calendar.repository.CalendarRepository
import com.example.domain.ui.feature.categories.repository.CategoriesRepository
import com.example.domain.ui.feature.goals.repository.GoalsRepository
import com.example.domain.ui.feature.notifications.repository.NotificationsRepository
import com.example.domain.ui.feature.profile.repository.ProfileRepository
import com.example.domain.ui.feature.settings.repository.SettingsRepository
import com.example.domain.ui.feature.support.repository.SupportRepository
import com.example.domain.ui.feature.transactions.repository.TransactionsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindAccountsRepository(impl: AccountsRepositoryImpl): AccountsRepository

    @Binds
    @Singleton
    abstract fun bindAnalyticsRepository(impl: AnalyticsRepositoryImpl): AnalyticsRepository

    @Binds
    @Singleton
    abstract fun bindCalendarRepository(impl: CalendarRepositoryImpl): CalendarRepository

    @Binds
    @Singleton
    abstract fun bindCategoriesRepository(impl: CategoriesRepositoryImpl): CategoriesRepository

    @Binds
    @Singleton
    abstract fun bindGoalsRepository(impl: GoalsRepositoryImpl): GoalsRepository

    @Binds
    @Singleton
    abstract fun bindNotificationsRepository(impl: NotificationRepositoryImpl): NotificationsRepository

    @Binds
    @Singleton
    abstract fun bindProfileRepository(impl: ProfileRepositoryImpl): ProfileRepository

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(impl: SettingsRepositoryImpl): SettingsRepository

    @Binds
    @Singleton
    abstract fun bindSupportRepository(impl: SupportRepositoryImpl): SupportRepository

    @Binds
    @Singleton
    abstract fun bindTransactionsRepository(impl: TransactionsRepositoryImpl): TransactionsRepository

}