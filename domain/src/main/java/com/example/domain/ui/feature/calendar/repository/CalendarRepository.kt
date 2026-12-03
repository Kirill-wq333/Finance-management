package com.example.domain.ui.feature.calendar.repository

import com.example.domain.ui.feature.calendar.model.DayDetail
import com.example.domain.ui.feature.calendar.model.MonthCalendar

interface CalendarRepository {
    suspend fun month(year: Long, month: Long): Result<MonthCalendar>
    suspend fun day(date: String): Result<DayDetail>
}
