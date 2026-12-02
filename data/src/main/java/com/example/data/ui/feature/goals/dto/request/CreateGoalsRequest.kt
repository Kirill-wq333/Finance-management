package com.example.data.ui.feature.goals.dto.request

import kotlinx.serialization.SerialName

data class CreateGoalsRequest(
    val name: String?,
    @SerialName("target_amount") val targetAmount: Long?,
    val icon: String? = null,
    @SerialName("current_amount") val currentAmount: Long? = null,
    val deadline: String? = null
)
