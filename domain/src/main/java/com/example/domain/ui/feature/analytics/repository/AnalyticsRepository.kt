package com.example.domain.ui.feature.analytics.repository

import com.example.domain.ui.feature.analytics.model.ByCategoryReport
import com.example.domain.ui.feature.analytics.model.TimeSeries
import com.example.domain.ui.feature.analytics.model.WeeklyChart

interface AnalyticsRepository {
    suspend fun summary(period: String?, referenceDate: String?): Result<Any?>
    suspend fun weeklyChart(year: Long?, month: Long?): Result<WeeklyChart>
    suspend fun byCategory(
        period: String?,
        referenceDate: String?,
        type: String?
    ): Result<ByCategoryReport>
    suspend fun day(): Result<TimeSeries>
    suspend fun week(): Result<TimeSeries>
    suspend fun month(): Result<TimeSeries>
    suspend fun year(): Result<TimeSeries>
}
