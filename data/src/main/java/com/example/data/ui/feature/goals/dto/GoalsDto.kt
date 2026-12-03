package com.example.data.ui.feature.goals.dto

import com.example.domain.ui.feature.goals.model.Goal
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GoalsDto(
    val id: Int,
    @SerialName("user_id") val userId: Int,
    val name: String,
    val icon: String,
    @SerialName("target_amount") val targetAmount: Long,
    @SerialName("current_amount") val currentAmount: Long,
    val deadline: String,
    @SerialName("created_at") val createdAt: String,
    val percent: Long
) {
    companion object {
        fun GoalsDto.toGoal(): Goal =
            Goal(
                id = id.toLong(),
                userId = userId.toLong(),
                name = name,
                icon = icon,
                targetAmount = targetAmount,
                currentAmount = currentAmount,
                deadline = deadline,
                createdAt = createdAt,
                percent = percent
            )
    }
}
