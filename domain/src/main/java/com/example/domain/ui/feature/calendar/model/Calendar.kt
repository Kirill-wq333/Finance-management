package com.example.domain.ui.feature.calendar.model

import com.example.domain.ui.feature.transactions.model.Transaction

data class MonthCalendar(
    val year: Long,
    val month: Long,
    val days: List<DayItem>,
    val monthTotals: MonthTotals
)

data class DayItem(
    val date: String,
    val income: Long,
    val expense: Long,
    val net: Long,
    val count: Long
)

data class MonthTotals(
    val income: Long,
    val expense: Long,
    val net: Long
)

data class DayDetail(
    val date: String,
    val items: List<Transaction>,
    val count: Long
)
