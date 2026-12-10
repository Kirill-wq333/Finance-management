package com.example.data.ui.feature.calendar

import com.example.data.ui.feature.calendar.datasource.CalendarApiService
import com.example.data.ui.feature.calendar.dto.response.CalendarDateResponse.Companion.toDayDetail
import com.example.data.ui.feature.calendar.dto.response.ResultsDayMonthResponse.Companion.toMonthCalendar
import com.example.domain.ui.feature.calendar.model.DayDetail
import com.example.domain.ui.feature.calendar.model.MonthCalendar
import com.example.domain.ui.feature.calendar.repository.CalendarRepository
import javax.inject.Inject

class CalendarRepositoryImpl @Inject constructor(
    private val apiService: CalendarApiService
) : CalendarRepository {

    override suspend fun month(year: Long, month: Long): Result<MonthCalendar> = runCatching {
        val response = apiService.getResultsDayMonth(year, month)
        if (!response.success) error(response.message)
        response.data.toMonthCalendar()
    }

    override suspend fun day(date: String): Result<DayDetail> = runCatching {
        val response = apiService.getCalendarDate(date)
        if (!response.success) error(response.message)
        response.data.toDayDetail()
    }
}
