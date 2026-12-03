package com.example.domain.ui.feature.transactions.model

data class TransactionCreate(
    val type: String,                   // "expense" | "income"
    val amount: Double,
    val title: String,
    val categoryId: Long? = null,
    val note: String? = null,
    val date: String? = null,
    val time: String? = null,
    val accountId: Long? = null
)

data class TransactionUpdate(
    val type: String? = null,
    val amount: Double? = null,
    val title: String? = null,
    val note: String? = null,
    val date: String? = null,
    val time: String? = null,
    val categoryId: Long? = null,
    val accountId: Long? = null
)
