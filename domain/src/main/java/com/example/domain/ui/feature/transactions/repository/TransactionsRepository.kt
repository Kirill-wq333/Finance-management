package com.example.domain.ui.feature.transactions.repository

import com.example.domain.ui.feature.transactions.model.Transaction
import com.example.domain.ui.feature.transactions.model.TransactionsPage

interface TransactionsRepository {
    suspend fun list(
        type: String? = null,
        categoryId: Long? = null,
        from: String? = null,
        to: String? = null,
        search: String? = null,
        period: String? = null,
        referenceDate: String? = null,
        page: Long? = null,
        limit: Long? = null
    ): Result<TransactionsPage>

    suspend fun create(
        type: String?,
        amount: Double?,
        title: String?,
        categoryId: Long?,
        note: String?,
        date: String?,
        time: String?,
        accountId: Long?
    ): Result<Transaction>

    suspend fun detail(id: Long): Result<Transaction>

    suspend fun update(
        id: Long,
        amount: Double?,
        title: String?,
        note: String?,
        date: String?,
        time: String?,
        categoryId: Long?,
        type: String?
    ): Result<Transaction>

    suspend fun delete(id: Long): Result<Any?>
}
