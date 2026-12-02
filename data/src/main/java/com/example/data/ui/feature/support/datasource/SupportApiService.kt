package com.example.data.ui.feature.support.datasource

import com.example.data.ui.feature.support.dto.ChatsDto
import com.example.data.ui.feature.support.dto.ContactsDto
import com.example.data.ui.feature.support.dto.SupportDto
import com.example.data.ui.feature.support.dto.TicketsDto
import com.example.data.ui.feature.support.dto.request.ChatsMessageRequest
import com.example.data.ui.feature.support.dto.request.SupportChatsRequest
import com.example.data.ui.feature.support.dto.request.SupportTicketsRequest
import com.example.data.ui.feature.support.dto.response.ChatsResponse
import com.example.data.ui.feature.support.dto.response.MessageResponse
import com.example.data.ui.network.annotation.WithAuthorization
import com.example.domain.ui.utils.PagedResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface SupportApiService {

    @GET("support/faqs")
    fun  getSupportFaqs(@Query("category") category: String): PagedResponse<SupportDto>


    @GET("support/faqs/categories")
    fun getFaqsCategories(): PagedResponse<List<String>>

    @GET("support/faqs/search")
    fun getFaqsSearch(@Query("q") q: String): PagedResponse<SupportDto>

    @GET("support/contacts")
    fun getSupportContacts(): PagedResponse<List<ContactsDto>>

    @WithAuthorization
    @POST("support/tickets")
    fun postSupportTickets(@Body request: SupportTicketsRequest): PagedResponse<TicketsDto>

    @WithAuthorization
    @GET("support/tickets")
    fun getSupportTickets(): PagedResponse<TicketsDto>

    @WithAuthorization
    @GET("support/chats")
    fun getSupportChats(): PagedResponse<ChatsResponse>

    @WithAuthorization
    @POST("support/chats")
    fun postSupportChats(@Body request: SupportChatsRequest): PagedResponse<ChatsDto>

    @WithAuthorization
    @GET("support/chats/{id}")
    fun getSupportChat(@Path("id") id: Int): PagedResponse<ChatsDto>

    @WithAuthorization
    @POST("support/chats/{id}/messages")
    fun postChatsMessage(
        @Path("id") id: Int,
        @Body request: ChatsMessageRequest
    ): PagedResponse<MessageResponse>

    @WithAuthorization
    @POST("support/chats/{id}/end")
    fun postChatsEnd(@Path("id") id: Int): PagedResponse<ChatsDto>
}