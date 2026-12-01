package com.example.data.ui.feature.accounts.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class AccountsSummaryResponse(
    val totalBalance: Double,
    val totalExpense: Double,
    val monthlyBudget: Int,
    val percentUsed: Int,
    val statusMessage: String,
    val savingsOnGoals: SavingsOnGoals,
    val revenueLastWeek: Int,
    val foodLastWeek: Int,
    val currency: String
)

data class SavingsOnGoals(
    val percent: Int,
    val currentAmount: Int,
    val targetAmount: Int,
    val goals: List<Goals>,
)

@Serializable
data class Goals(
    val id: Int,
    val name: String,
    val icon: String,
    @SerialName("target_amount")val targetAmount: Int,
    @SerialName("current_amount")val currentAmount: Int
)