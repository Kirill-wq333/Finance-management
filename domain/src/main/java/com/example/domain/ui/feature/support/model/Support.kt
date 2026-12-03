package com.example.domain.ui.feature.support.model

data class Faq(
    val id: Long,
    val question: String,
    val answer: String,
    val category: String,
    val createdAt: String
)

data class Contact(
    val id: Long,
    val name: String,
    val icon: String,
    val url: String,
    val isDefault: Long
)

data class SupportTicket(
    val id: Long,
    val userId: Long,
    val subject: String,
    val message: String,
    val status: String,
    val createdAt: String
)

data class Chat(
    val id: Long,
    val userId: Long,
    val title: String,
    val status: String,
    val lastMessage: String,
    val lastMessageAt: String,
    val createdAt: String,
    val endedAt: String
)

data class ChatMessage(
    val id: Long,
    val chatId: Long,
    val sender: String,
    val message: String,
    val createdAt: String
)

data class ChatDetail(
    val id: Long,
    val userId: Long,
    val title: String,
    val status: String,
    val lastMessage: String,
    val lastMessageAt: String,
    val createdAt: String,
    val endedAt: String,
    val messages: List<ChatMessage>
)

data class ChatsList(
    val active: List<Chat>,
    val ended: List<Chat>
)

data class ChatMessageResult(
    val userMessage: ChatMessage,
    val agentReply: String
)
