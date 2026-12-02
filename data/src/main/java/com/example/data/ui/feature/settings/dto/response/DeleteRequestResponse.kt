package com.example.data.ui.feature.settings.dto.response

data class DeleteRequestResponse(
    val requestId: Int,
    val message: String,
    val warnings: List<String>
)
