package com.example.data.ui.feature.calendar.dto

import kotlinx.serialization.Serializable

@Serializable
data class MonthTotals(
    val income: Long,
    val expense: Long,
    val net: Long
)
