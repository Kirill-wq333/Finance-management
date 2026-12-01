package com.example.data.ui.feature.categories.dto.response

import com.example.data.ui.feature.categories.dto.CategoriesTransactionsDto

data class CategoriesTransactionsResponse(
    val items: List<CategoriesTransactionsDto>,
    val total: Double
)
