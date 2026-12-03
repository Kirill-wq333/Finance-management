package com.example.data.ui.feature.support

import com.example.data.ui.feature.support.datasource.SupportApiService
import com.example.data.ui.feature.support.dto.ChatsDto.Companion.toChat
import com.example.data.ui.feature.support.dto.ChatsDto.Companion.toChatDetail
import com.example.data.ui.feature.support.dto.ContactsDto.Companion.toContact
import com.example.data.ui.feature.support.dto.SupportDto.Companion.toFaq
import com.example.data.ui.feature.support.dto.TicketsDto.Companion.toSupportTicket
import com.example.data.ui.feature.support.dto.request.ChatsMessageRequest
import com.example.data.ui.feature.support.dto.request.SupportChatsRequest
import com.example.data.ui.feature.support.dto.request.SupportTicketsRequest
import com.example.data.ui.feature.support.dto.response.ChatsResponse.Companion.toChatsList
import com.example.data.ui.feature.support.dto.response.MessageResponse.Companion.toChatMessageResult
import com.example.domain.ui.feature.support.model.Chat
import com.example.domain.ui.feature.support.model.ChatDetail
import com.example.domain.ui.feature.support.model.ChatMessageResult
import com.example.domain.ui.feature.support.model.ChatsList
import com.example.domain.ui.feature.support.model.Contact
import com.example.domain.ui.feature.support.model.Faq
import com.example.domain.ui.feature.support.model.SupportTicket
import com.example.domain.ui.feature.support.repository.SupportRepository
import javax.inject.Inject

class SupportRepositoryImpl @Inject constructor(
    private val apiService: SupportApiService
) : SupportRepository {

    override suspend fun faqs(category: String?): Result<List<Faq>> = runCatching {
        val response = apiService.getSupportFaqs(category ?: "")
        if (!response.success) error(response.message)
        listOf(response.data.toFaq())
    }

    override suspend fun faqCategories(): Result<List<String>> = runCatching {
        val response = apiService.getFaqsCategories()
        if (!response.success) error(response.message)
        response.data
    }

    override suspend fun faqSearch(q: String): Result<List<Faq>> = runCatching {
        val response = apiService.getFaqsSearch(q)
        if (!response.success) error(response.message)
        listOf(response.data.toFaq())
    }

    override suspend fun contacts(): Result<List<Contact>> = runCatching {
        val response = apiService.getSupportContacts()
        if (!response.success) error(response.message)
        response.data.map { it.toContact() }
    }

    override suspend fun createTicket(subject: String, message: String): Result<SupportTicket> = runCatching {
        val response = apiService.postSupportTickets(
            SupportTicketsRequest(subject, message)
        )
        if (!response.success) error(response.message)
        response.data.toSupportTicket()
    }

    override suspend fun tickets(): Result<List<SupportTicket>> = runCatching {
        val response = apiService.getSupportTickets()
        if (!response.success) error(response.message)
        listOf(response.data.toSupportTicket())
    }

    override suspend fun chats(): Result<ChatsList> = runCatching {
        val response = apiService.getSupportChats()
        if (!response.success) error(response.message)
        response.data.toChatsList()
    }

    override suspend fun createChat(title: String?): Result<Chat> = runCatching {
        val response = apiService.postSupportChats(SupportChatsRequest(title))
        if (!response.success) error(response.message)
        response.data.toChat()
    }

    override suspend fun chat(id: Long): Result<ChatDetail> = runCatching {
        val response = apiService.getSupportChat(id.toInt())
        if (!response.success) error(response.message)
        // getSupportChat returns ChatsDto without messages — empty messages list
        response.data.toChatDetail()
    }

    override suspend fun sendMessage(id: Long, message: String): Result<ChatMessageResult> = runCatching {
        val response = apiService.postChatsMessage(
            id.toInt(),
            ChatsMessageRequest(message)
        )
        if (!response.success) error(response.message)
        response.data.toChatMessageResult()
    }

    override suspend fun endChat(id: Long): Result<Chat> = runCatching {
        val response = apiService.postChatsEnd(id.toInt())
        if (!response.success) error(response.message)
        response.data.toChat()
    }
}
