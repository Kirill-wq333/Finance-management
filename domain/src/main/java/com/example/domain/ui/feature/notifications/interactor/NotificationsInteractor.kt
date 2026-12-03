package com.example.domain.ui.feature.notifications.interactor

import com.example.domain.ui.feature.notifications.model.NotificationsList
import com.example.domain.ui.feature.notifications.repository.NotificationsRepository
import javax.inject.Inject

class NotificationsInteractor @Inject constructor(
    private val notificationsRepository: NotificationsRepository
) {
    suspend fun list(unread: Boolean?): Result<NotificationsList> =
        notificationsRepository.list(unread)

    suspend fun markRead(id: Long): Result<Any?> = notificationsRepository.markRead(id)

    suspend fun markAllRead(): Result<Any?> = notificationsRepository.markAllRead()

    suspend fun delete(id: Long): Result<Any?> = notificationsRepository.delete(id)
}
