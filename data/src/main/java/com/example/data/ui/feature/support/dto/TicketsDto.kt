package com.example.data.ui.feature.support.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TicketsDto(
    val id: Int,
    @SerialName("user_id") val userId: Int,
    val subject: String,
    val message: String,
    val status: String,
    @SerialName("created_at") val createdAt: String
)
