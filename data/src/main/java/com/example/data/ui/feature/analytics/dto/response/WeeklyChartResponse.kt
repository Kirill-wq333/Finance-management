package com.example.data.ui.feature.analytics.dto.response

import com.example.data.ui.feature.analytics.dto.WeeksDto
import com.example.data.ui.feature.analytics.dto.WeeksDto.Companion.toWeekItem
import com.example.domain.ui.feature.analytics.model.WeeklyChart

data class WeeklyChartResponse(
    val title: String,
    val year: String,
    val month: Long,
    val weeks: List<WeeksDto>,
    val yAxisMax: Long
) {
    companion object {
        fun WeeklyChartResponse.toWeeklyChart(): WeeklyChart =
            WeeklyChart(
                title = title,
                year = year,
                month = month,
                weeks = weeks.map { it.toWeekItem() },
                yAxisMax = yAxisMax
            )
    }
}
