package com.example.data.ui.feature.analytics.dto.response

import com.example.data.ui.feature.analytics.dto.ByCategoryDto

data class ByCategoryResponse(
    val period: String,
    val type: String,
    val from: String,
    val to: String,
    val grandTotal: String,
    val items: List<ByCategoryDto>
)
