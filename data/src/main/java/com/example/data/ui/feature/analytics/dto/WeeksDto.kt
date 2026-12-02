package com.example.data.ui.feature.analytics.dto

import kotlinx.serialization.Serializable

@Serializable
data class WeeksDto(
    val label: String,
    val income: Double,
    val expense: Double,
    val net: Double
)
