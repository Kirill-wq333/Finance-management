package com.example.data.ui.feature.support.dto.response

import com.example.data.ui.feature.support.dto.MessageDto
import com.example.data.ui.feature.support.dto.MessageDto.Companion.toChatMessage
import com.example.domain.ui.feature.support.model.ChatMessageResult

data class MessageResponse(
    val userMessage: MessageDto,
    val agentReply: String
) {
    companion object {
        fun MessageResponse.toChatMessageResult(): ChatMessageResult =
            ChatMessageResult(
                userMessage = userMessage.toChatMessage(),
                agentReply = agentReply
            )
    }
}
