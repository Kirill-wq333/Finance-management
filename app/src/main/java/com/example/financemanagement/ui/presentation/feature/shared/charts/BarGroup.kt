package com.example.financemanagement.ui.presentation.feature.shared.charts

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class BarGroup(
    val label: String,           // "Mon", "Tue", ...
    val bars: List<BarValue>     // обычно 2: income + expense
)

data class BarValue(
    val value: Float,
    val color: Color
)

data class CategorySlice(
    val label: String,           // "Groceries", "Others"
    val value: Float,            // абсолютное значение
    val color: Color
)

data class SavingsGoal(
    val title: String,           // "Travel", "Car"
    val percent: Int,            // 30, 50
    val icon: ImageVector,       // иконка машины/самолёта
    val ringColor: Color,
    val bgColor: Color
)