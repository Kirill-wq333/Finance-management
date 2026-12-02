package com.example.data.ui.feature.support.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SupportDto(
    val id: Int,
    val question: String,
    val answer: String,
    val category: String,
    @SerialName("created_at") val createdAt: String,
)
