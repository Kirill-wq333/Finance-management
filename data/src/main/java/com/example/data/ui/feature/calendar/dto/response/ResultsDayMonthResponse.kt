package com.example.data.ui.feature.calendar.dto.response

import com.example.data.ui.feature.calendar.dto.DaysDto
import com.example.data.ui.feature.calendar.dto.MonthTotals

data class ResultsDayMonthResponse(
    val year: Long,
    val month: Long,
    val days: List<DaysDto>,
    val monthTotals: MonthTotals,
)
