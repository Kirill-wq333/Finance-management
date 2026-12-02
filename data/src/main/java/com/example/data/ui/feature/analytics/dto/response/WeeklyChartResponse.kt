package com.example.data.ui.feature.analytics.dto.response

import com.example.data.ui.feature.analytics.dto.WeeksDto

data class WeeklyChartResponse(
    val title: String,
    val year: String,
    val month: Long,
    val weeks: List<WeeksDto>,
    val yAxisMax: Long
)
