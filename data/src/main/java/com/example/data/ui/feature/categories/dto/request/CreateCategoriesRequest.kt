package com.example.data.ui.feature.categories.dto.request

import com.example.data.ui.feature.categories.TypeCategories

data class CreateCategoriesRequest(
    val name: String?,
    val icon: String?,
    val color: String?,
    val type: TypeCategories?
)
