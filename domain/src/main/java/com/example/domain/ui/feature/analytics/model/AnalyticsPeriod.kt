package com.example.domain.ui.feature.analytics.model

enum class AnalyticsPeriod(val value: String) {
    DAILY("daily"),
    WEEKLY("weekly"),
    MONTHLY("monthly"),
    YEARLY("yearly");

    companion object {
        fun fromValue(value: String?): AnalyticsPeriod? =
            values().firstOrNull { it.value == value }
    }
}
