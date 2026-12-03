package com.example.data.ui.feature.transactions.dto

import com.example.domain.ui.feature.transactions.model.Summary

data class SummaryDto(
    val income: Double,
    val expense: Double,
    val net: Double,
    val count: Long
) {
    companion object {
        fun SummaryDto.toSummary(): Summary =
            Summary(
                income = income,
                expense = expense,
                net = net,
                count = count
            )
    }
}
