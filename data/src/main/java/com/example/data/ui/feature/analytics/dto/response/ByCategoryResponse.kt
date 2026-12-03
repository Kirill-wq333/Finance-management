package com.example.data.ui.feature.analytics.dto.response

import com.example.data.ui.feature.analytics.dto.ByCategoryDto
import com.example.data.ui.feature.analytics.dto.ByCategoryDto.Companion.toCategoryStat
import com.example.domain.ui.feature.analytics.model.ByCategoryReport

data class ByCategoryResponse(
    val period: String,
    val type: String,
    val from: String,
    val to: String,
    val grandTotal: String,
    val items: List<ByCategoryDto>
) {
    companion object {
        fun ByCategoryResponse.toByCategoryReport(): ByCategoryReport =
            ByCategoryReport(
                period = period,
                type = type,
                from = from,
                to = to,
                grandTotal = grandTotal,
                items = items.map { it.toCategoryStat() }
            )
    }
}
