package com.example.data.ui.feature.categories

import com.example.data.ui.feature.categories.TypeCategories
import com.example.data.ui.feature.categories.datasource.CategoriesApiService
import com.example.data.ui.feature.categories.dto.CategoriesDto.Companion.toCategory
import com.example.data.ui.feature.categories.dto.request.CreateCategoriesRequest
import com.example.data.ui.feature.categories.dto.response.CategoriesTransactionsResponse.Companion.toCategoryTransactions
import com.example.domain.ui.feature.categories.model.Category
import com.example.domain.ui.feature.categories.model.CategoryTransactions
import com.example.domain.ui.feature.categories.repository.CategoriesRepository
import javax.inject.Inject

class CategoriesRepositoryImpl @Inject constructor(
    private val apiService: CategoriesApiService
) : CategoriesRepository {

    override suspend fun list(type: String?): Result<List<Category>> = runCatching {
        val typeEnum = type?.let { runCatching { TypeCategories.valueOf(it.uppercase()) }.getOrNull() }
        val response = apiService.getCategories(typeEnum)
        if (!response.success) error(response.message)
        response.data.map { it.toCategory() }
    }

    override suspend fun create(
        name: String?,
        icon: String?,
        color: String?,
        type: String?
    ): Result<Category> = runCatching {
        val typeEnum = type?.let { runCatching { TypeCategories.valueOf(it.uppercase()) }.getOrNull() }
        val response = apiService.postCategories(
            CreateCategoriesRequest(name, icon, color, typeEnum)
        )
        if (!response.success) error(response.message)
        response.data.toCategory()
    }

    override suspend fun update(
        id: Long,
        name: String?,
        icon: String?,
        color: String?,
        type: String?
    ): Result<Category> = runCatching {
        val typeEnum = type?.let { runCatching { TypeCategories.valueOf(it.uppercase()) }.getOrNull() }
        apiService.putCategories(
            CreateCategoriesRequest(name, icon, color, typeEnum),
            id.toInt()
        )
        // putCategories has no return type — re-fetch via GET
        val list = apiService.getCategories(null)
        if (!list.success) error(list.message)
        list.data.firstOrNull { it.id == id }?.toCategory()
            ?: error("Updated category $id not found")
    }

    override suspend fun delete(id: Long): Result<Any?> = runCatching {
        val response = apiService.deleteCategories(id.toInt())
        if (!response.success) error(response.message)
        response.data
    }

    override suspend fun transactions(id: Long): Result<CategoryTransactions> = runCatching {
        val response = apiService.getCategoriesTransactions(id.toInt())
        if (!response.success) error(response.message)
        response.data.toCategoryTransactions()
    }
}
