package com.example.data.ui.feature.calendar.datasource

import com.example.data.ui.feature.calendar.dto.response.CalendarDateResponse
import com.example.data.ui.feature.calendar.dto.response.ResultsDayMonthResponse
import com.example.data.ui.network.annotation.WithAuthorization
import com.example.domain.ui.utils.PagedResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface CalendarApiService {

    @WithAuthorization
    @GET("calendar/{year}/{month}")
    fun getResultsDayMonth(
        @Path("year") year: Long,
        @Path("month") month: Long
    ): PagedResponse<ResultsDayMonthResponse>

    @WithAuthorization
    @GET("calendar/day/{date}")
    fun getCalendarDate(@Path("date") date: String): PagedResponse<CalendarDateResponse>

}