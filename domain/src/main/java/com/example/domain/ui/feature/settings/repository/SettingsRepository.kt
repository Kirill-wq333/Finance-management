package com.example.domain.ui.feature.settings.repository

import com.example.domain.ui.feature.settings.model.DeleteRequestResult
import com.example.domain.ui.feature.settings.model.Settings

interface SettingsRepository {
    suspend fun get(): Result<Settings>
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
    ): Result<Settings>
    suspend fun deleteAccount(password: String): Result<Any?>
    suspend fun requestDeletion(password: String, reason: String): Result<DeleteRequestResult>
    suspend fun confirmDeletion(requestId: Long): Result<Any?>
    suspend fun cancelDeletion(requestId: Long): Result<Any?>
}
