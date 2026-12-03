package com.example.domain.ui.feature.analytics.model

data class WeeklyChart(
    val title: String,
    val year: String,
    val month: Long,
    val weeks: List<WeekItem>,
    val yAxisMax: Long
)

data class WeekItem(
    val label: String,
    val income: Double,
    val expense: Double,
    val net: Double
)

data class ByCategoryReport(
    val period: String,
    val type: String,
    val from: String,
    val to: String,
    val grandTotal: String,
    val items: List<CategoryStat>
)

data class CategoryStat(
    val id: Long,
    val name: String,
    val icon: String,
    val color: String,
    val count: Long,
    val total: Long,
    val percent: Long
)

data class TimeSeries(
    val period: String,
    val from: String,
    val to: String,
    val items: List<WeekItem>
)
