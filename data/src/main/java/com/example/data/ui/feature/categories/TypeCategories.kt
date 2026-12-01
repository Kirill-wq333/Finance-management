package com.example.data.ui.feature.categories

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class TypeCategories {
    @SerialName("expense") EXPENSE,
    @SerialName("income") INCOME
}