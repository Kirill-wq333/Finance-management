package com.example.data.ui.core

import com.example.data.ui.feature.accounts.AccountsRepositoryImpl
import com.example.data.ui.feature.accounts.datasource.AccountsApiSource
import com.example.data.ui.feature.analytics.AnalyticsRepositoryImpl
import com.example.data.ui.feature.analytics.datasource.AnalyticsApiService
import com.example.data.ui.feature.auth.AuthRepositoryImpl
import com.example.data.ui.feature.auth.datasource.AuthApiServices
import com.example.data.ui.feature.calendar.CalendarRepositoryImpl
import com.example.data.ui.feature.calendar.datasource.CalendarApiService
import com.example.data.ui.feature.categories.CategoriesRepositoryImpl
import com.example.data.ui.feature.categories.datasource.CategoriesApiService
import com.example.data.ui.feature.goals.GoalsRepositoryImpl
import com.example.data.ui.feature.goals.datasource.GoalsApiService
import com.example.data.ui.feature.notifications.NotificationRepositoryImpl
import com.example.data.ui.feature.notifications.datasource.NotificationApiService
import com.example.data.ui.feature.profile.ProfileRepositoryImpl
import com.example.data.ui.feature.profile.datasource.ProfileApiService
import com.example.data.ui.feature.settings.SettingsRepositoryImpl
import com.example.data.ui.feature.settings.datasource.SettingsApiService
import com.example.data.ui.feature.support.SupportRepositoryImpl
import com.example.data.ui.feature.support.datasource.SupportApiService
import com.example.data.ui.feature.transactions.TransactionsRepositoryImpl
import com.example.data.ui.feature.transactions.datasource.TransactionsApiService
import com.example.data.ui.storage.tokenprovider.TokenProvider
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class RepositoryModule {

    @Provides
    @Singleton
    fun provideAuthRepository(
        apiServices: AuthApiServices,
        tokenProvider: TokenProvider,
    ): AuthRepositoryImpl = AuthRepositoryImpl(apiServices,tokenProvider)

    @Provides
    @Singleton
    fun provideAccountsRepository(
        apiService: AccountsApiSource
    ): AccountsRepositoryImpl = AccountsRepositoryImpl(apiService)

    @Provides
    @Singleton
    fun provideAnalyticsRepository(
        apiService: AnalyticsApiService
    ): AnalyticsRepositoryImpl = AnalyticsRepositoryImpl(apiService)

    @Provides
    @Singleton
    fun provideCalendarRepository(
        apiService: CalendarApiService
    ): CalendarRepositoryImpl = CalendarRepositoryImpl(apiService)

    @Provides
    @Singleton
    fun provideCategoriesRepository(
        apiService: CategoriesApiService
    ): CategoriesRepositoryImpl = CategoriesRepositoryImpl(apiService)

    @Provides
    @Singleton
    fun provideGoalsRepository(
        apiService: GoalsApiService
    ): GoalsRepositoryImpl = GoalsRepositoryImpl(apiService)

    @Provides
    @Singleton
    fun provideNotificationRepository(
        apiService: NotificationApiService
    ): NotificationRepositoryImpl = NotificationRepositoryImpl(apiService)

    @Provides
    @Singleton
    fun provideProfileRepository(
        apiService: ProfileApiService
    ): ProfileRepositoryImpl = ProfileRepositoryImpl(apiService)


    @Provides
    @Singleton
    fun provideSettingsRepository(
        apiService: SettingsApiService
    ): SettingsRepositoryImpl = SettingsRepositoryImpl(apiService)

    @Provides
    @Singleton
    fun provideSupportRepository(
        apiService: SupportApiService
    ): SupportRepositoryImpl = SupportRepositoryImpl(apiService)

    @Provides
    @Singleton
    fun provideTransactionsRepository(
        apiService: TransactionsApiService
    ): TransactionsRepositoryImpl = TransactionsRepositoryImpl(apiService)

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth {
        return FirebaseAuth.getInstance()
    }
}