package com.example.data.ui.feature.transactions.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TransactionsDto(
    val id: Int,
    @SerialName("user_id") val userId: Int,
    @SerialName("account_id") val accountId: Int,
    @SerialName("category_id") val categoryId: Int,
    val type: String,
    val amount: Int,
    val title: String,
    val note: String,
    val date: String,
    val time: String,
    @SerialName("created_at") val createdAt: String,
    @SerialName("updated_at") val updatedAt: String,
    @SerialName("category_name") val categoryName: String,
    @SerialName("category_icon") val categoryIcon: String,
    @SerialName("category_color") val categoryColor: String
){}
