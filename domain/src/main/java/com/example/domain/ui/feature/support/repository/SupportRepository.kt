package com.example.domain.ui.feature.support.repository

import com.example.domain.ui.feature.support.model.ChatsList
import com.example.domain.ui.feature.support.model.Chat
import com.example.domain.ui.feature.support.model.ChatDetail
import com.example.domain.ui.feature.support.model.ChatMessageResult
import com.example.domain.ui.feature.support.model.Contact
import com.example.domain.ui.feature.support.model.Faq
import com.example.domain.ui.feature.support.model.SupportTicket

interface SupportRepository {
    suspend fun faqs(category: String?): Result<List<Faq>>
    suspend fun faqCategories(): Result<List<String>>
    suspend fun faqSearch(q: String): Result<List<Faq>>
    suspend fun contacts(): Result<List<Contact>>
    suspend fun createTicket(subject: String, message: String): Result<SupportTicket>
    suspend fun tickets(): Result<List<SupportTicket>>
    suspend fun chats(): Result<ChatsList>
    suspend fun createChat(title: String?): Result<Chat>
    suspend fun chat(id: Long): Result<ChatDetail>
    suspend fun sendMessage(id: Long, message: String): Result<ChatMessageResult>
    suspend fun endChat(id: Long): Result<Chat>
}
