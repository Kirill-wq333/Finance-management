package com.example.domain.ui.feature.support.interactor

import com.example.domain.ui.feature.support.model.Chat
import com.example.domain.ui.feature.support.model.ChatDetail
import com.example.domain.ui.feature.support.model.ChatMessageResult
import com.example.domain.ui.feature.support.model.ChatsList
import com.example.domain.ui.feature.support.model.Contact
import com.example.domain.ui.feature.support.model.Faq
import com.example.domain.ui.feature.support.model.SupportTicket
import com.example.domain.ui.feature.support.repository.SupportRepository
import javax.inject.Inject

class SupportInteractor @Inject constructor(
    private val supportRepository: SupportRepository
) {
    suspend fun faqs(category: String?): Result<List<Faq>> =
        supportRepository.faqs(category)

    suspend fun faqCategories(): Result<List<String>> =
        supportRepository.faqCategories()

    suspend fun faqSearch(q: String): Result<List<Faq>> =
        supportRepository.faqSearch(q)

    suspend fun contacts(): Result<List<Contact>> = supportRepository.contacts()

    suspend fun createTicket(subject: String, message: String): Result<SupportTicket> =
        supportRepository.createTicket(subject, message)

    suspend fun tickets(): Result<List<SupportTicket>> = supportRepository.tickets()

    suspend fun chats(): Result<ChatsList> = supportRepository.chats()

    suspend fun createChat(title: String?): Result<Chat> =
        supportRepository.createChat(title)

    suspend fun chat(id: Long): Result<ChatDetail> = supportRepository.chat(id)

    suspend fun sendMessage(id: Long, message: String): Result<ChatMessageResult> =
        supportRepository.sendMessage(id, message)

    suspend fun endChat(id: Long): Result<Chat> = supportRepository.endChat(id)
}
