package com.example.data.ui.feature.goals.dto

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
)
