package com.example.data.ui.feature.notifications.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NotificationDto(
    val id: Int,
    @SerialName("user_id") val userId: Int,
    val title: String,
    val message: String,
    val type: String,
    @SerialName("is_read") val isRead: String,
    @SerialName("created_at") val createdAt: String
)
