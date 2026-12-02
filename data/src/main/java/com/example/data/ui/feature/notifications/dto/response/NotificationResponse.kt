package com.example.data.ui.feature.notifications.dto.response

import com.example.data.ui.feature.notifications.dto.NotificationDto

data class NotificationResponse(
    val items: List<NotificationDto>,
    val unreadCount: Long
)
