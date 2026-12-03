package com.example.data.ui.feature.analytics

import com.example.data.ui.feature.analytics.Period
import com.example.data.ui.feature.analytics.datasource.AnalyticsApiService
import com.example.data.ui.feature.analytics.dto.response.ByCategoryResponse.Companion.toByCategoryReport
import com.example.data.ui.feature.analytics.dto.response.TimeSeriesResponse.Companion.toTimeSeries
import com.example.data.ui.feature.analytics.dto.response.WeeklyChartResponse.Companion.toWeeklyChart
import com.example.domain.ui.feature.analytics.model.ByCategoryReport
import com.example.domain.ui.feature.analytics.model.TimeSeries
import com.example.domain.ui.feature.analytics.model.WeeklyChart
import com.example.domain.ui.feature.analytics.repository.AnalyticsRepository
import javax.inject.Inject

class AnalyticsRepositoryImpl @Inject constructor(
    private val apiService: AnalyticsApiService
) : AnalyticsRepository {

    override suspend fun summary(period: String?, referenceDate: String?): Result<Any?> = runCatching {
        val periodEnum = period?.let { runCatching { Period.valueOf(it.uppercase()) }.getOrNull() }
        apiService.getSummary(periodEnum, referenceDate)
        // AnalyticsApiService.getSummary has no return type — fix ApiService to expose real data
        error("AnalyticsApiService.getSummary has no return type — fix ApiService")
    }

    override suspend fun weeklyChart(year: Long?, month: Long?): Result<WeeklyChart> = runCatching {
        val response = apiService.getWeeklyChart(year, month)
        if (!response.success) error(response.message)
        response.data.toWeeklyChart()
    }

    override suspend fun byCategory(
        period: String?,
        referenceDate: String?,
        type: String?
    ): Result<ByCategoryReport> = runCatching {
        val typeEnum = type?.let { runCatching { com.example.data.ui.feature.categories.TypeCategories.valueOf(it.uppercase()) }.getOrNull() }
        val response = apiService.getByCategory(period, referenceDate, typeEnum)
        if (!response.success) error(response.message)
        response.data.toByCategoryReport()
    }

    override suspend fun day(): Result<TimeSeries> = runCatching {
        val response = apiService.getDay()
        if (!response.success) error(response.message)
        response.data.toTimeSeries()
    }

    override suspend fun week(): Result<TimeSeries> = runCatching {
        val response = apiService.getWeek()
        if (!response.success) error(response.message)
        response.data.toTimeSeries()
    }

    override suspend fun month(): Result<TimeSeries> = runCatching {
        val response = apiService.getMonth()
        if (!response.success) error(response.message)
        response.data.toTimeSeries()
    }

    override suspend fun year(): Result<TimeSeries> = runCatching {
        val response = apiService.getYear()
        if (!response.success) error(response.message)
        response.data.toTimeSeries()
    }
}
