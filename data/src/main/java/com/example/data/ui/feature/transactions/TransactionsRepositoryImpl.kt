package com.example.data.ui.feature.transactions

import com.example.data.ui.feature.categories.TypeCategories
import com.example.data.ui.feature.transactions.datasource.TransactionsApiService
import com.example.data.ui.feature.transactions.dto.TransactionsDto.Companion.toTransaction
import com.example.data.ui.feature.transactions.dto.request.CreateTransactionsRequest
import com.example.data.ui.feature.transactions.dto.request.UpdatedTransactionsRequest
import com.example.data.ui.feature.transactions.dto.response.TransactionsResponse.Companion.toTransactionsPage
import com.example.domain.ui.feature.transactions.model.Transaction
import com.example.domain.ui.feature.transactions.model.TransactionsPage
import com.example.domain.ui.feature.transactions.repository.TransactionsRepository
import javax.inject.Inject

class TransactionsRepositoryImpl @Inject constructor(
    private val apiService: TransactionsApiService
) : TransactionsRepository {

    override suspend fun list(
        type: String?,
        categoryId: Long?,
        from: String?,
        to: String?,
        search: String?,
        period: String?,
        referenceDate: String?,
        page: Long?,
        limit: Long?
    ): Result<TransactionsPage> = runCatching {
        val typeEnum = type?.let { runCatching { TypeCategories.valueOf(it.uppercase()) }.getOrNull() }
        val response = apiService.getTransactions(
            typeEnum, categoryId, from, to, search, period, referenceDate, page, limit
        )
        if (!response.success) error(response.message)
        response.data.toTransactionsPage()
    }

    override suspend fun create(
        type: String?,
        amount: Double?,
        title: String?,
        categoryId: Long?,
        note: String?,
        date: String?,
        time: String?,
        accountId: Long?
    ): Result<Transaction> = runCatching {
        val typeEnum = type?.let { runCatching { TypeCategories.valueOf(it.uppercase()) }.getOrNull() }
        val response = apiService.postTransactions(
            CreateTransactionsRequest(
                type = typeEnum,
                amount = amount,
                title = title,
                categoryId = categoryId,
                note = note,
                date = date,
                time = time,
                accountId = accountId
            )
        )
        if (!response.success) error(response.message)
        response.data.toTransaction()
    }

    override suspend fun detail(id: Long): Result<Transaction> = runCatching {
        val response = apiService.getTransaction(id.toInt())
        if (!response.success) error(response.message)
        response.data.toTransaction()
    }

    override suspend fun update(
        id: Long,
        amount: Double?,
        title: String?,
        note: String?,
        date: String?,
        time: String?,
        categoryId: Long?,
        type: String?
    ): Result<Transaction> = runCatching {
        val typeEnum = type?.let { runCatching { TypeCategories.valueOf(it.uppercase()) }.getOrNull() }
        val response = apiService.putTransactions(
            id.toInt(),
            UpdatedTransactionsRequest(
                amount = amount,
                title = title,
                note = note,
                date = date,
                time = time,
                categoryId = categoryId,
                type = typeEnum
            )
        )
        if (!response.success) error(response.message)
        response.data.toTransaction()
    }

    override suspend fun delete(id: Long): Result<Any?> = runCatching {
        val response = apiService.deleteTransactions(id.toInt())
        if (!response.success) error(response.message)
        response.data
    }
}
