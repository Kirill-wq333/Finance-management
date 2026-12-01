package com.example.data.ui.feature.transactions.dto

data class PaginationDto(
    val page: Long,
    val limit: Long,
    val total: Long,
    val totalPages: Long
)
