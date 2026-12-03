package com.example.domain.ui.feature.settings.model

data class Settings(
    val userId: Long,
    val pushNotifications: Boolean,
    val emailNotifications: Boolean,
    val biometricLogin: Boolean,
    val monthlyReports: Boolean,
    val currency: String,
    val language: String,
    val theme: String,
    val generalNotification: Boolean,
    val sound: Boolean,
    val soundCall: Boolean,
    val vibrate: Boolean,
    val transactionUpdate: Boolean,
    val expenseReminder: Boolean,
    val budgetNotifications: Boolean,
    val lowBalanceAlerts: Boolean,
    val updatedAt: String
)

data class DeleteRequestResult(
    val requestId: Long,
    val message: String,
    val warnings: List<String>
)
