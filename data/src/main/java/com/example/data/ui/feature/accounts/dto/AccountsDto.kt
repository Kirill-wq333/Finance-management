package com.example.data.ui.feature.accounts.dto

import com.example.domain.ui.feature.accounts.model.Account
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AccountsDto(
    val id: Int,
    @SerialName("user_id") val userId: Int,
    val name: String,
    val type: String,
    val balance: Double,
    val currency: String,
    @SerialName("created_at") val createdAt: String
) {
    companion object {
        fun AccountsDto.toAccount(): Account =
            Account(
                id = id.toLong(),
                userId = userId.toLong(),
                name = name,
                type = type,
                balance = balance,
                currency = currency,
                createdAt = createdAt
            )
    }
}
