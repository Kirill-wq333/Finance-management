package com.example.data.ui.feature.support.dto

import com.example.domain.ui.feature.support.model.SupportTicket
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
) {
    companion object {
        fun TicketsDto.toSupportTicket(): SupportTicket =
            SupportTicket(
                id = id.toLong(),
                userId = userId.toLong(),
                subject = subject,
                message = message,
                status = status,
                createdAt = createdAt
            )
    }
}
