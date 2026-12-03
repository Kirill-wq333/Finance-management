package com.example.data.ui.feature.notifications

import com.example.data.ui.feature.notifications.datasource.NotificationApiService
import com.example.data.ui.feature.notifications.dto.response.NotificationResponse.Companion.toNotificationsList
import com.example.domain.ui.feature.notifications.model.NotificationsList
import com.example.domain.ui.feature.notifications.repository.NotificationsRepository
import javax.inject.Inject

class NotificationRepositoryImpl @Inject constructor(
    private val apiService: NotificationApiService
) : NotificationsRepository {

    override suspend fun list(unread: Boolean?): Result<NotificationsList> = runCatching {
        val response = apiService.getNotification(unread)
        if (!response.success) error(response.message)
        response.data.toNotificationsList()
    }

    override suspend fun markRead(id: Long): Result<Any?> = runCatching {
        val response = apiService.postNotification(id.toInt())
        if (!response.success) error(response.message)
        response.data
    }

    override suspend fun markAllRead(): Result<Any?> = runCatching {
        val response = apiService.postNotifications()
        if (!response.success) error(response.message)
        response.data
    }

    override suspend fun delete(id: Long): Result<Any?> = runCatching {
        val response = apiService.deleteNotification(id.toInt())
        if (!response.success) error(response.message)
        response.data
    }
}
