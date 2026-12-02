package com.example.domain.ui.utils

data class PagedResponseNull<T>(
    val success: Boolean,
    val message: String,
    val data: T? = null
)

data class PagedResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T
)
