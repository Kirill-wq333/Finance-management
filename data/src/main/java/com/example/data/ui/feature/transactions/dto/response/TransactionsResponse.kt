package com.example.data.ui.feature.transactions.dto.response

import com.example.data.ui.feature.transactions.dto.PaginationDto
import com.example.data.ui.feature.transactions.dto.SummaryDto
import com.example.data.ui.feature.transactions.dto.TransactionsDto

data class TransactionsResponse(
    val items: List<TransactionsDto>,
    val pagination: PaginationDto,
    val summary: SummaryDto
)
