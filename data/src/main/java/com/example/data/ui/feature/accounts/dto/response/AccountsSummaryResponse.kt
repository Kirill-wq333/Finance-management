package com.example.data.ui.feature.accounts.dto.response

import com.example.data.ui.feature.accounts.dto.response.Goals.Companion.toGoalSummary
import com.example.data.ui.feature.accounts.dto.response.SavingsOnGoals.Companion.toSavingsOnGoals
import com.example.domain.ui.feature.accounts.model.AccountSummary
import com.example.domain.ui.feature.accounts.model.GoalSummary
import com.example.domain.ui.feature.accounts.model.SavingsOnGoals as DomainSavingsOnGoals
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
) {
    companion object {
        fun AccountsSummaryResponse.toAccountSummary(): AccountSummary =
            AccountSummary(
                totalBalance = totalBalance,
                totalExpense = totalExpense,
                monthlyBudget = monthlyBudget.toLong(),
                percentUsed = percentUsed.toLong(),
                statusMessage = statusMessage,
                savingsOnGoals = savingsOnGoals.toSavingsOnGoals(),
                revenueLastWeek = revenueLastWeek.toLong(),
                foodLastWeek = foodLastWeek.toLong(),
                currency = currency
            )
    }
}

data class SavingsOnGoals(
    val percent: Int,
    val currentAmount: Int,
    val targetAmount: Int,
    val goals: List<Goals>,
) {
    companion object {
        fun SavingsOnGoals.toSavingsOnGoals(): DomainSavingsOnGoals =
            DomainSavingsOnGoals(
                percent = percent.toLong(),
                currentAmount = currentAmount.toLong(),
                targetAmount = targetAmount.toLong(),
                goals = goals.map { it.toGoalSummary() }
            )
    }
}

@Serializable
data class Goals(
    val id: Int,
    val name: String,
    val icon: String,
    @SerialName("target_amount")val targetAmount: Int,
    @SerialName("current_amount")val currentAmount: Int
) {
    companion object {
        fun Goals.toGoalSummary(): GoalSummary =
            GoalSummary(
                id = id.toLong(),
                name = name,
                icon = icon,
                targetAmount = targetAmount.toLong(),
                currentAmount = currentAmount.toLong()
            )
    }
}
