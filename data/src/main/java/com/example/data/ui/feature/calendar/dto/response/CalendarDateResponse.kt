package com.example.data.ui.feature.calendar.dto.response

import com.example.data.ui.feature.transactions.dto.TransactionsDto

data class CalendarDateResponse(
    val date: String,
    val items: List<TransactionsDto>,
    val count: Long
)
