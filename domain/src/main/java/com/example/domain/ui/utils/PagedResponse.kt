package com.example.domain.ui.utils

data class PagedResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T? = null
)
