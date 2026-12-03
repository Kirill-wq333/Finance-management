package com.example.data.ui.feature.calendar.dto.response

import com.example.data.ui.feature.transactions.dto.TransactionsDto
import com.example.data.ui.feature.transactions.dto.TransactionsDto.Companion.toTransaction
import com.example.domain.ui.feature.calendar.model.DayDetail

data class CalendarDateResponse(
    val date: String,
    val items: List<TransactionsDto>,
    val count: Long
) {
    companion object {
        fun CalendarDateResponse.toDayDetail(): DayDetail =
            DayDetail(
                date = date,
                items = items.map { it.toTransaction() },
                count = count
            )
    }
}
