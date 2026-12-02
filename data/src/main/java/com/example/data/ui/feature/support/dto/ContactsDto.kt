package com.example.data.ui.feature.support.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ContactsDto(
    val id: Int,
    val name: String,
    val icon: String,
    val url: String,
    @SerialName("is_default") val isDefault: Long
)
