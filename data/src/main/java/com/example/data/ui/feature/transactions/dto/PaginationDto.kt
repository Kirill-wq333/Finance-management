package com.example.data.ui.feature.transactions.dto

import com.example.domain.ui.feature.transactions.model.Pagination

data class PaginationDto(
    val page: Long,
    val limit: Long,
    val total: Long,
    val totalPages: Long
) {
    companion object {
        fun PaginationDto.toPagination(): Pagination =
            Pagination(
                page = page,
                limit = limit,
                total = total,
                totalPages = totalPages
            )
    }
}
