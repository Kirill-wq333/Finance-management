package com.example.data.ui.feature.transactions.dto

import com.example.domain.ui.feature.transactions.model.Transaction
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
){
    companion object {
        fun TransactionsDto.toTransaction(): Transaction =
            Transaction(
                id = id.toLong(),
                userId = userId.toLong(),
                accountId = accountId.toLong(),
                categoryId = categoryId.toLong(),
                type = type,
                amount = amount.toDouble(),
                title = title,
                note = note,
                date = date,
                time = time,
                createdAt = createdAt,
                updatedAt = updatedAt,
                categoryName = categoryName,
                categoryIcon = categoryIcon,
                categoryColor = categoryColor
            )
    }
}
