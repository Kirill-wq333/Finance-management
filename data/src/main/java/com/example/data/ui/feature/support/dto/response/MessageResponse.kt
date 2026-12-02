package com.example.data.ui.feature.support.dto.response

import com.example.data.ui.feature.support.dto.MessageDto

data class MessageResponse(
    val userMessage: MessageDto,
    val agentReply: String
)
