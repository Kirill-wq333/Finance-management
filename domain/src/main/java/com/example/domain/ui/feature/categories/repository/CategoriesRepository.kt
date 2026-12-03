package com.example.domain.ui.feature.categories.repository

import com.example.domain.ui.feature.categories.model.Category
import com.example.domain.ui.feature.categories.model.CategoryTransactions

interface CategoriesRepository {
    suspend fun list(type: String?): Result<List<Category>>
    suspend fun create(
        name: String?,
        icon: String?,
        color: String?,
        type: String?
    ): Result<Category>
    suspend fun update(
        id: Long,
        name: String?,
        icon: String?,
        color: String?,
        type: String?
    ): Result<Category>
    suspend fun delete(id: Long): Result<Any?>
    suspend fun transactions(id: Long): Result<CategoryTransactions>
}
