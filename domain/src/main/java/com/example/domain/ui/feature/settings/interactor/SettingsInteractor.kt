package com.example.domain.ui.feature.settings.interactor

import com.example.domain.ui.feature.settings.model.DeleteRequestResult
import com.example.domain.ui.feature.settings.model.Settings
import com.example.domain.ui.feature.settings.repository.SettingsRepository
import javax.inject.Inject

class SettingsInteractor @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    suspend fun get(): Result<Settings> = settingsRepository.get()

    suspend fun update(
        pushNotifications: Boolean,
        emailNotifications: Boolean,
        biometricLogin: Boolean,
        monthlyReports: Boolean,
        currency: String,
        language: String,
        theme: String,
        generalNotification: Boolean,
        sound: Boolean,
        soundCall: Boolean,
        vibrate: Boolean,
        transactionUpdate: Boolean,
        expenseReminder: Boolean,
        budgetNotifications: Boolean,
        lowBalanceAlerts: Boolean
    ): Result<Settings> =
        settingsRepository.update(
            pushNotifications, emailNotifications, biometricLogin, monthlyReports,
            currency, language, theme, generalNotification, sound, soundCall, vibrate,
            transactionUpdate, expenseReminder, budgetNotifications, lowBalanceAlerts
        )

    suspend fun deleteAccount(password: String): Result<Any?> =
        settingsRepository.deleteAccount(password)

    suspend fun requestDeletion(password: String, reason: String): Result<DeleteRequestResult> =
        settingsRepository.requestDeletion(password, reason)

    suspend fun confirmDeletion(requestId: Long): Result<Any?> =
        settingsRepository.confirmDeletion(requestId)

    suspend fun cancelDeletion(requestId: Long): Result<Any?> =
        settingsRepository.cancelDeletion(requestId)
}
