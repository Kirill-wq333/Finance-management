package com.example.data.ui.feature.support.dto

import com.example.domain.ui.feature.support.model.Contact
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ContactsDto(
    val id: Int,
    val name: String,
    val icon: String,
    val url: String,
    @SerialName("is_default") val isDefault: Long
) {
    companion object {
        fun ContactsDto.toContact(): Contact =
            Contact(
                id = id.toLong(),
                name = name,
                icon = icon,
                url = url,
                isDefault = isDefault
            )
    }
}
