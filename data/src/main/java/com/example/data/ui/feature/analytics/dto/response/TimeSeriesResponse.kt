package com.example.data.ui.feature.analytics.dto.response

import com.example.data.ui.feature.analytics.dto.WeeksDto

data class TimeSeriesResponse(
    val period: String,
    val from: String,
    val to: String,
    val items: List<WeeksDto>
)
