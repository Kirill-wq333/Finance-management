package com.example.domain.ui.feature.notifications.model

data class Notification(
    val id: Long,
    val userId: Long,
    val title: String,
    val message: String,
    val type: String,
    val isRead: Boolean,
    val createdAt: String
)

data class NotificationsList(
    val items: List<Notification>,
    val unreadCount: Long
)
