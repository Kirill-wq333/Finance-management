package com.example.domain.ui.feature.categories.model

data class Category(
    val id: Long,
    val userId: Long,
    val name: String,
    val icon: String,
    val color: String,
    val type: String,
    val isDefault: Long,
    val createdAt: String
)

data class CategoryTransaction(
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

data class CategoryTransactions(
    val items: List<CategoryTransaction>,
    val total: Double
)
