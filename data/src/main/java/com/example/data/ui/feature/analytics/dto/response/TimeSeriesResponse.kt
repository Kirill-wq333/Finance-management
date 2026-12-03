package com.example.data.ui.feature.analytics.dto.response

import com.example.data.ui.feature.analytics.dto.WeeksDto
import com.example.data.ui.feature.analytics.dto.WeeksDto.Companion.toWeekItem
import com.example.domain.ui.feature.analytics.model.TimeSeries

data class TimeSeriesResponse(
    val period: String,
    val from: String,
    val to: String,
    val items: List<WeeksDto>
) {
    companion object {
        fun TimeSeriesResponse.toTimeSeries(): TimeSeries =
            TimeSeries(
                period = period,
                from = from,
                to = to,
                items = items.map { it.toWeekItem() }
            )
    }
}
