package com.example.data.ui.feature.categories.dto

import com.example.domain.ui.feature.categories.model.Category
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CategoriesDto(
    val id: Long,
    @SerialName("user_id") val userId: Int,
    val name: String,
    val icon: String,
    val color: String,
    val type: String,
    @SerialName("is_default") val isDefault: Long,
    @SerialName("created_at") val createdAt: String
) {
    companion object {
        fun CategoriesDto.toCategory(): Category =
            Category(
                id = id,
                userId = userId.toLong(),
                name = name,
                icon = icon,
                color = color,
                type = type,
                isDefault = isDefault,
                createdAt = createdAt
            )
    }
}
