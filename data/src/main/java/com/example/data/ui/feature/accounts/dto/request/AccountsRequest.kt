package com.example.data.ui.feature.accounts.dto.request

data class AccountsRequest(
    val name: String,
    val type: String?,
    val balance: Double?,
    val currency: String?
)
