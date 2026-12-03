package com.example.domain.ui.feature.transactions.model

data class Transaction(
    val id: Long,
    val userId: Long,
    val accountId: Long,
    val categoryId: Long,
    val type: String,
    val amount: Double,
    val title: String,
    val note: String,
    val date: String,
    val time: String,
    val createdAt: String,
    val updatedAt: String,
    val categoryName: String,
    val categoryIcon: String,
    val categoryColor: String
)

data class Pagination(
    val page: Long,
    val limit: Long,
    val total: Long,
    val totalPages: Long
)

data class Summary(
    val income: Double,
    val expense: Double,
    val net: Double,
    val count: Long
)

data class TransactionsPage(
    val items: List<Transaction>,
    val pagination: Pagination,
    val summary: Summary
)
