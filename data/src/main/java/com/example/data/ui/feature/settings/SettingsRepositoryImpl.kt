package com.example.data.ui.feature.settings

import com.example.data.ui.feature.settings.datasource.SettingsApiService
import com.example.data.ui.feature.settings.dto.SettingsDto.Companion.toSettings
import com.example.data.ui.feature.settings.dto.request.ConfirmRequest
import com.example.data.ui.feature.settings.dto.request.DeleteAccountRequest
import com.example.data.ui.feature.settings.dto.request.DeleteRequest
import com.example.data.ui.feature.settings.dto.request.UpdateSettingsRequest
import com.example.data.ui.feature.settings.dto.response.DeleteRequestResponse.Companion.toDeleteRequestResult
import com.example.domain.ui.feature.settings.model.DeleteRequestResult
import com.example.domain.ui.feature.settings.model.Settings
import com.example.domain.ui.feature.settings.repository.SettingsRepository
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val apiService: SettingsApiService
) : SettingsRepository {

    override suspend fun get(): Result<Settings> = runCatching {
        val response = apiService.getSettings()
        if (!response.success) error(response.message)
        response.data.toSettings()
    }

    override suspend fun update(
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
    ): Result<Settings> = runCatching {
        apiService.putSettings(
            UpdateSettingsRequest(
                pushNotifications = pushNotifications,
                emailNotifications = emailNotifications,
                biometricLogin = biometricLogin,
                monthlyReports = monthlyReports,
                currency = currency,
                language = language,
                theme = theme,
                generalNotification = generalNotification,
                sound = sound,
                soundCall = soundCall,
                vibrate = vibrate,
                transactionUpdate = transactionUpdate,
                expenseReminder = expenseReminder,
                budgetNotification = budgetNotifications,
                lowBalanceAlert = lowBalanceAlerts
            )
        )
        // putSettings has no return type — re-fetch via GET
        val response = apiService.getSettings()
        if (!response.success) error(response.message)
        response.data.toSettings()
    }

    override suspend fun deleteAccount(password: String): Result<Any?> = runCatching {
        val response = apiService.deleteSettings(DeleteAccountRequest(password))
        if (!response.success) error(response.message)
        response.data
    }

    override suspend fun requestDeletion(password: String, reason: String): Result<DeleteRequestResult> = runCatching {
        val response = apiService.postDeleteRequest(DeleteRequest(password, reason))
        if (!response.success) error(response.message)
        response.data.toDeleteRequestResult()
    }

    override suspend fun confirmDeletion(requestId: Long): Result<Any?> = runCatching {
        val response = apiService.postAccountConfirm(ConfirmRequest(requestId.toInt()))
        if (!response.success) error(response.message)
        response.data
    }

    override suspend fun cancelDeletion(requestId: Long): Result<Any?> = runCatching {
        val response = apiService.postAccountCancel(ConfirmRequest(requestId.toInt()))
        if (!response.success) error(response.message)
        response.data
    }
}
