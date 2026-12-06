package com.example.financemanagement.ui.presentation.feature.shared.floatLabel

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.feature.shared.statistics.Goals
import com.example.financemanagement.ui.theme.FinanceMTypography

@Composable
fun CategoryInformation(
    modifier: Modifier = Modifier,
    icon: Int,
    titleGoals: String,
    percent: Int
) {
    Column(
        modifier = modifier
    ) {
        Row() {
            Column() { }
            Goals(
                title = titleGoals,
                percent = percent,
                icon = icon,
            )
        }
        Column() { }
    }
}

@Composable
fun Goal(
    modifier: Modifier = Modifier,
    goal: String
) {
    Column() {
        Row() {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.ic_goal),
                contentDescription = null,
                tint = Color.Unspecified
            )
            Spacer(modifier = Modifier.width(3.dp))
            Text(
                text = stringResource(R.string.goal)
            )
        }
        Text(
            text = goal,
            color = MaterialTheme.colorScheme.outline,
            style = FinanceMTypography.titleLarge,
        )
    }
}