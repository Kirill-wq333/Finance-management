package com.example.data.ui.feature.support.dto.response

import com.example.data.ui.feature.support.dto.ChatsDto

data class ChatsResponse(
    val active: List<ChatsDto>,
    val ended: List<ChatsDto>
)
