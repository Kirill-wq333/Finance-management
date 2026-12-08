package com.example.financemanagement.ui.presentation.feature.shared.floatLabel

import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.feature.shared.statistics.SmallGoals

@Composable
fun SavingsOnGoalsInformation(
    modifier: Modifier = Modifier,
    percent: Int
) {
    Row() {
        SmallGoals(
            title = R.string.saving_on_goals,
            percent = percent,
            icon = R.drawable.ic_car,
        )
    }
}