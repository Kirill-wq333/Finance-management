package com.example.data.ui.feature.categories.dto.response

import com.example.data.ui.feature.categories.dto.CategoriesTransactionsDto
import com.example.data.ui.feature.categories.dto.CategoriesTransactionsDto.Companion.toCategoryTransaction
import com.example.domain.ui.feature.categories.model.CategoryTransactions

data class CategoriesTransactionsResponse(
    val items: List<CategoriesTransactionsDto>,
    val total: Double
) {
    companion object {
        fun CategoriesTransactionsResponse.toCategoryTransactions(): CategoryTransactions =
            CategoryTransactions(
                items = items.map { it.toCategoryTransaction() },
                total = total
            )
    }
}
