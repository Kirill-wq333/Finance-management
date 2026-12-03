package com.example.data.ui.feature.notifications.dto

import com.example.domain.ui.feature.notifications.model.Notification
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
) {
    companion object {
        fun NotificationDto.toNotification(): Notification =
            Notification(
                id = id.toLong(),
                userId = userId.toLong(),
                title = title,
                message = message,
                type = type,
                isRead = isRead == "1" || isRead.equals("true", true),
                createdAt = createdAt
            )
    }
}
