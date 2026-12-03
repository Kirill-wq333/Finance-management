package com.example.data.ui.feature.support.dto.response

import com.example.data.ui.feature.support.dto.ChatsDto
import com.example.data.ui.feature.support.dto.ChatsDto.Companion.toChat
import com.example.domain.ui.feature.support.model.ChatsList

data class ChatsResponse(
    val active: List<ChatsDto>,
    val ended: List<ChatsDto>
) {
    companion object {
        fun ChatsResponse.toChatsList(): ChatsList =
            ChatsList(
                active = active.map { it.toChat() },
                ended = ended.map { it.toChat() }
            )
    }
}
