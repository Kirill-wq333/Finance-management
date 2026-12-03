package com.example.domain.ui.feature.analytics.interactor

import com.example.domain.ui.feature.analytics.model.ByCategoryReport
import com.example.domain.ui.feature.analytics.model.TimeSeries
import com.example.domain.ui.feature.analytics.model.WeeklyChart
import com.example.domain.ui.feature.analytics.repository.AnalyticsRepository
import javax.inject.Inject

class AnalyticsInteractor @Inject constructor(
    private val analyticsRepository: AnalyticsRepository
) {
    suspend fun summary(period: String?, referenceDate: String?): Result<Any?> =
        analyticsRepository.summary(period, referenceDate)

    suspend fun weeklyChart(year: Long?, month: Long?): Result<WeeklyChart> =
        analyticsRepository.weeklyChart(year, month)

    suspend fun byCategory(
        period: String?,
        referenceDate: String?,
        type: String?
    ): Result<ByCategoryReport> =
        analyticsRepository.byCategory(period, referenceDate, type)

    suspend fun day(): Result<TimeSeries> = analyticsRepository.day()

    suspend fun week(): Result<TimeSeries> = analyticsRepository.week()

    suspend fun month(): Result<TimeSeries> = analyticsRepository.month()

    suspend fun year(): Result<TimeSeries> = analyticsRepository.year()
}
