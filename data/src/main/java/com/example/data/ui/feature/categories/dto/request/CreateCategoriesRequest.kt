package com.example.data.ui.feature.categories.dto.request

import com.example.data.ui.feature.categories.TypeCategories

data class CreateCategoriesRequest(
    val name: String? = null,
    val icon: String? = null,
    val color: String? = null,
    val type: TypeCategories? = null
)
