package com.example.data.ui.feature.calendar.dto.response

import com.example.data.ui.feature.calendar.dto.DaysDto
import com.example.data.ui.feature.calendar.dto.DaysDto.Companion.toDayItem
import com.example.data.ui.feature.calendar.dto.MonthTotals
import com.example.data.ui.feature.calendar.dto.MonthTotals.Companion.toDomainMonthTotals
import com.example.domain.ui.feature.calendar.model.MonthCalendar

data class ResultsDayMonthResponse(
    val year: Long,
    val month: Long,
    val days: List<DaysDto>,
    val monthTotals: MonthTotals,
) {
    companion object {
        fun ResultsDayMonthResponse.toMonthCalendar(): MonthCalendar =
            MonthCalendar(
                year = year,
                month = month,
                days = days.map { it.toDayItem() },
                monthTotals = monthTotals.toDomainMonthTotals()
            )
    }
}
