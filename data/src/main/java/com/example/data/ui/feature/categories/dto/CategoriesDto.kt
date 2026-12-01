package com.example.data.ui.feature.categories.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CategoriesDto(
    val id: Long,
    @SerialName("user_id") val userId: Long,
    val name: String,
    val icon: String,
    val color: String,
    val type: String,
    @SerialName("is_default") val isDefault: Long,
    @SerialName("created_at") val createdAt: String
)