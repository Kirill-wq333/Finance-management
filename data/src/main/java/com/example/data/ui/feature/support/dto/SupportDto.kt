package com.example.data.ui.feature.support.dto

import com.example.domain.ui.feature.support.model.Faq
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SupportDto(
    val id: Int,
    val question: String,
    val answer: String,
    val category: String,
    @SerialName("created_at") val createdAt: String,
) {
    companion object {
        fun SupportDto.toFaq(): Faq =
            Faq(
                id = id.toLong(),
                question = question,
                answer = answer,
                category = category,
                createdAt = createdAt
            )
    }
}
