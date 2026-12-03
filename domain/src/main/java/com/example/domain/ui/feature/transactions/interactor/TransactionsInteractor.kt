package com.example.domain.ui.feature.transactions.interactor

import com.example.domain.ui.feature.transactions.model.Transaction
import com.example.domain.ui.feature.transactions.model.TransactionsPage
import com.example.domain.ui.feature.transactions.repository.TransactionsRepository
import javax.inject.Inject

class TransactionsInteractor @Inject constructor(
    private val transactionsRepository: TransactionsRepository
) {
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
    ): Result<TransactionsPage> =
        transactionsRepository.list(
            type, categoryId, from, to, search, period, referenceDate, page, limit
        )

    suspend fun create(
        type: String?,
        amount: Double?,
        title: String?,
        categoryId: Long?,
        note: String?,
        date: String?,
        time: String?,
        accountId: Long?
    ): Result<Transaction> =
        transactionsRepository.create(
            type, amount, title, categoryId, note, date, time, accountId
        )

    suspend fun detail(id: Long): Result<Transaction> =
        transactionsRepository.detail(id)

    suspend fun update(
        id: Long,
        amount: Double?,
        title: String?,
        note: String?,
        date: String?,
        time: String?,
        categoryId: Long?,
        type: String?
    ): Result<Transaction> =
        transactionsRepository.update(
            id, amount, title, note, date, time, categoryId, type
        )

    suspend fun delete(id: Long): Result<Any?> = transactionsRepository.delete(id)
}
