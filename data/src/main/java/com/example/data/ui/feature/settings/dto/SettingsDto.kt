package com.example.data.ui.feature.settings.dto

import com.example.domain.ui.feature.settings.model.Settings
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SettingsDto(
    @SerialName("user_id") val userId: Int,
    @SerialName("push_notifications") val pushNotifications: Boolean,
    @SerialName("email_notifications") val emailNotifications: Boolean,
    @SerialName("biometric_login") val biometricLogin: Boolean,
    @SerialName("monthly_reports") val monthlyReports: Boolean,
    val currency: String,
    val language: String,
    val theme: String,
    @SerialName("general_notification") val generalNotification: Boolean,
    val sound: Boolean,
    @SerialName("sound_call")val soundCall: Boolean,
    val vibrate: Boolean,
    @SerialName("transaction_update") val transactionUpdate: Boolean,
    @SerialName("expense_reminder") val expenseReminder: Boolean,
    @SerialName("budget_notifications") val budgetNotification: Boolean,
    @SerialName("low_balance_alert") val lowBalanceAlert: Boolean,
    @SerialName("updated_at") val updatedAt: String
) {
    companion object {
        fun SettingsDto.toSettings(): Settings =
            Settings(
                userId = userId.toLong(),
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
                budgetNotifications = budgetNotification,
                lowBalanceAlerts = lowBalanceAlert,
                updatedAt = updatedAt
            )
    }
}
