package com.example.domain.ui.feature.calendar.interactor

import com.example.domain.ui.feature.calendar.model.DayDetail
import com.example.domain.ui.feature.calendar.model.MonthCalendar
import com.example.domain.ui.feature.calendar.repository.CalendarRepository
import javax.inject.Inject

class CalendarInteractor @Inject constructor(
    private val calendarRepository: CalendarRepository
) {
    suspend fun month(year: Long, month: Long): Result<MonthCalendar> =
        calendarRepository.month(year, month)

    suspend fun day(date: String): Result<DayDetail> =
        calendarRepository.day(date)
}
