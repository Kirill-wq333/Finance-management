package com.example.domain.ui.feature.notifications.repository

import com.example.domain.ui.feature.notifications.model.NotificationsList

interface NotificationsRepository {
    suspend fun list(unread: Boolean?): Result<NotificationsList>
    suspend fun markRead(id: Long): Result<Any?>
    suspend fun markAllRead(): Result<Any?>
    suspend fun delete(id: Long): Result<Any?>
}
