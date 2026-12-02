package com.example.data.ui.feature.support.dto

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
)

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

}

@Serializable
data class MessageDto(
    val id: Int,
    @SerialName("chat_id") val chatId: Int,
    val sender: String,
    val message: String,
    @SerialName("created_at") val createdAt: String
){

}