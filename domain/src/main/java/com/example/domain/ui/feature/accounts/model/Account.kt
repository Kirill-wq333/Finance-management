package com.example.domain.ui.feature.accounts.model

data class Account(
    val id: Long,
    val userId: Long,
    val name: String,
    val type: String,
    val balance: Double,
    val currency: String,
    val createdAt: String
)

data class AccountSummary(
    val totalBalance: Double,
    val totalExpense: Double,
    val monthlyBudget: Long,
    val percentUsed: Long,
    val statusMessage: String,
    val savingsOnGoals: SavingsOnGoals,
    val revenueLastWeek: Long,
    val foodLastWeek: Long,
    val currency: String
)

data class SavingsOnGoals(
    val percent: Long,
    val currentAmount: Long,
    val targetAmount: Long,
    val goals: List<GoalSummary>
)

data class GoalSummary(
    val id: Long,
    val name: String,
    val icon: String,
    val targetAmount: Long,
    val currentAmount: Long
)
