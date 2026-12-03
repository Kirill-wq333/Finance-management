package com.example.data.ui.feature.support.dto

import com.example.data.ui.feature.support.dto.MessageDto.Companion.toChatMessage
import com.example.domain.ui.feature.support.model.Chat
import com.example.domain.ui.feature.support.model.ChatDetail
import com.example.domain.ui.feature.support.model.ChatMessage
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChatsDto(
    val id: Int,
    @SerialName("user_id") val userId: Int,
    val title: String,
    val status: String,
    @SerialName("last_message") val lastMessage: String,
    @SerialName("last_message_at") val lastMessageAt: String,
    @SerialName("created_at") val createdAt: String,
    @SerialName("ended_at") val endedAt: String
) {
    companion object {
        fun ChatsDto.toChat(): Chat =
            Chat(
                id = id.toLong(),
                userId = userId.toLong(),
                title = title,
                status = status,
                lastMessage = lastMessage,
                lastMessageAt = lastMessageAt,
                createdAt = createdAt,
                endedAt = endedAt
            )

        fun ChatsDto.toChatDetail(): ChatDetail =
            ChatDetail(
                id = id.toLong(),
                userId = userId.toLong(),
                title = title,
                status = status,
                lastMessage = lastMessage,
                lastMessageAt = lastMessageAt,
                createdAt = createdAt,
                endedAt = endedAt,
                messages = emptyList()
            )
    }
}

data class ChatDto(
    val id: Int,
    @SerialName("user_id") val userId: Int,
    val title: String,
    val status: String,
    @SerialName("last_message") val lastMessage: String,
    @SerialName("last_message_at") val lastMessageAt: String,
    @SerialName("created_at") val createdAt: String,
    @SerialName("ended_at") val endedAt: String,
    val message: List<MessageDto>
){
    companion object {
        fun ChatDto.toChatDetail(): ChatDetail =
            ChatDetail(
                id = id.toLong(),
                userId = userId.toLong(),
                title = title,
                status = status,
                lastMessage = lastMessage,
                lastMessageAt = lastMessageAt,
                createdAt = createdAt,
                endedAt = endedAt,
                messages = message.map { it.toChatMessage() }
            )
    }
}

@Serializable
data class MessageDto(
    val id: Int,
    @SerialName("chat_id") val chatId: Int,
    val sender: String,
    val message: String,
    @SerialName("created_at") val createdAt: String
){
    companion object {
        fun MessageDto.toChatMessage(): ChatMessage =
            ChatMessage(
                id = id.toLong(),
                chatId = chatId.toLong(),
                sender = sender,
                message = message,
                createdAt = createdAt
            )
    }
}
