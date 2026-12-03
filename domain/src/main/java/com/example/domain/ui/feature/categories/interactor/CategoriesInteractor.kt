package com.example.domain.ui.feature.categories.interactor

import com.example.domain.ui.feature.categories.model.Category
import com.example.domain.ui.feature.categories.model.CategoryTransactions
import com.example.domain.ui.feature.categories.repository.CategoriesRepository
import javax.inject.Inject

class CategoriesInteractor @Inject constructor(
    private val categoriesRepository: CategoriesRepository
) {
    suspend fun list(type: String?): Result<List<Category>> =
        categoriesRepository.list(type)

    suspend fun create(
        name: String?,
        icon: String?,
        color: String?,
        type: String?
    ): Result<Category> = categoriesRepository.create(name, icon, color, type)

    suspend fun update(
        id: Long,
        name: String?,
        icon: String?,
        color: String?,
        type: String?
    ): Result<Category> = categoriesRepository.update(id, name, icon, color, type)

    suspend fun delete(id: Long): Result<Any?> = categoriesRepository.delete(id)

    suspend fun transactions(id: Long): Result<CategoryTransactions> =
        categoriesRepository.transactions(id)
}
