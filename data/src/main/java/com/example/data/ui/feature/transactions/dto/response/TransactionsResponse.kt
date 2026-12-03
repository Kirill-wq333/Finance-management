package com.example.data.ui.feature.transactions.dto.response

import com.example.data.ui.feature.transactions.dto.PaginationDto
import com.example.data.ui.feature.transactions.dto.PaginationDto.Companion.toPagination
import com.example.data.ui.feature.transactions.dto.SummaryDto
import com.example.data.ui.feature.transactions.dto.SummaryDto.Companion.toSummary
import com.example.data.ui.feature.transactions.dto.TransactionsDto
import com.example.data.ui.feature.transactions.dto.TransactionsDto.Companion.toTransaction
import com.example.domain.ui.feature.transactions.model.TransactionsPage

data class TransactionsResponse(
    val items: List<TransactionsDto>,
    val pagination: PaginationDto,
    val summary: SummaryDto
) {
    companion object {
        fun TransactionsResponse.toTransactionsPage(): TransactionsPage =
            TransactionsPage(
                items = items.map { it.toTransaction() },
                pagination = pagination.toPagination(),
                summary = summary.toSummary()
            )
    }
}
