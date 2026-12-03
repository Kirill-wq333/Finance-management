package com.example.domain.ui.feature.transactions.model

data class TransactionFilters(
    val type: String? = null,           // "expense" | "income"
    val categoryId: Long? = null,
    val from: String? = null,           // YYYY-MM-DD
    val to: String? = null,             // YYYY-MM-DD
    val search: String? = null,
    val period: String? = null,         // daily | weekly | monthly | yearly
    val referenceDate: String? = null,
    val page: Long = 1,
    val limit: Long = 50
)
