package com.example.data.ui.feature.transactions.dto.request

import com.example.data.ui.feature.categories.TypeCategories
import kotlinx.serialization.SerialName

data class CreateTransactionsRequest(
    val type: TypeCategories? = null,
    val amount: Double? = null,
    val title: String? = null,
    @SerialName("category_id") val categoryId: Long? = null,
    val note: String? = null,
    val date: String? = null,
    val time: String? = null,
    @SerialName("account_id") val accountId: Long? = null
)
