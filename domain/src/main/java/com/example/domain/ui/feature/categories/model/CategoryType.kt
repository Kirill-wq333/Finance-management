package com.example.domain.ui.feature.categories.model

enum class CategoryType(val value: String) {
    EXPENSE("expense"),
    INCOME("income");

    companion object {
        fun fromValue(value: String?): CategoryType? =
            values().firstOrNull { it.value == value }
    }
}
