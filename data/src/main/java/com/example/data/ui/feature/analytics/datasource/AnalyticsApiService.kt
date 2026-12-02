package com.example.data.ui.feature.analytics.datasource

import com.example.data.ui.feature.analytics.Period
import com.example.data.ui.feature.analytics.dto.response.ByCategoryResponse
import com.example.data.ui.feature.analytics.dto.response.TimeSeriesResponse
import com.example.data.ui.feature.analytics.dto.response.WeeklyChartResponse
import com.example.data.ui.feature.categories.TypeCategories
import com.example.data.ui.network.annotation.WithAuthorization
import com.example.domain.ui.utils.PagedResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface AnalyticsApiService {

    @WithAuthorization
    @GET("analytics/summary")
    fun getSummary(
        @Query("period") period: Period? = null,
        @Query("referenceDate") referenceDate: String? = null
    )

    @WithAuthorization
    @GET("analytics/weekly-chart")
    fun getWeeklyChart(
        @Query("year") year: Long? = null,
        @Query("month") month: Long? = null
    ): PagedResponse<WeeklyChartResponse>


    @WithAuthorization
    @GET("analytics/by-category")
    fun getByCategory(
        @Query("period") period: String? = null,
        @Query("referenceDate") referenceDate: String? = null,
        @Query("type") type: TypeCategories?
    ): PagedResponse<ByCategoryResponse>

    @WithAuthorization
    @GET("analytics/daily")
    fun getDay(): PagedResponse<TimeSeriesResponse>


    @WithAuthorization
    @GET("analytics/weekly")
    fun getWeek(): PagedResponse<TimeSeriesResponse>

    @WithAuthorization
    @GET("analytics/monthly")
    fun getMonth(): PagedResponse<TimeSeriesResponse>

    @WithAuthorization
    @GET("analytics/yearly")
    fun getYear(): PagedResponse<TimeSeriesResponse>
}