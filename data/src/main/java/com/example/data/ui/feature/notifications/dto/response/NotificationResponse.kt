package com.example.data.ui.feature.notifications.dto.response

import com.example.data.ui.feature.notifications.dto.NotificationDto
import com.example.data.ui.feature.notifications.dto.NotificationDto.Companion.toNotification
import com.example.domain.ui.feature.notifications.model.NotificationsList

data class NotificationResponse(
    val items: List<NotificationDto>,
    val unreadCount: Long
) {
    companion object {
        fun NotificationResponse.toNotificationsList(): NotificationsList =
            NotificationsList(
                items = items.map { it.toNotification() },
                unreadCount = unreadCount
            )
    }
}
