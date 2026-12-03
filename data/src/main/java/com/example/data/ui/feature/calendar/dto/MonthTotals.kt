package com.example.data.ui.feature.calendar.dto

import kotlinx.serialization.Serializable
import com.example.domain.ui.feature.calendar.model.MonthTotals as DomainMonthTotals

@Serializable
data class MonthTotals(
    val income: Long,
    val expense: Long,
    val net: Long
) {
    companion object {
        fun MonthTotals.toDomainMonthTotals(): DomainMonthTotals =
            DomainMonthTotals(
                income = income,
                expense = expense,
                net = net
            )
    }
}
