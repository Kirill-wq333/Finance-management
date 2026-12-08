package com.example.financemanagement.ui.presentation.feature.shared.floatLabel

import android.R.attr.maxWidth
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.feature.shared.button.checkbox.CheckBoxItem
import com.example.financemanagement.ui.presentation.feature.shared.statistics.Goals
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceManagementTheme
import com.example.financemanagement.ui.theme.FinanceTheme

@Preview
@Composable
private fun PreviewCategoryInformation() {
    FinanceManagementTheme(darkTheme = true) {
        CategoryInformation(
            icon = R.drawable.ic_car,
            titleGoals = "Travel",
            percent = 10,
            goal = 144.34,
            amount = 234.32,
            monthlyBudget = 1855.93
        )
    }
}

@Composable
fun CategoryInformation(
    modifier: Modifier = Modifier,
    icon: Int,
    titleGoals: String,
    percent: Int,
    goal: Double,
    amount: Double,
    monthlyBudget: Double,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(30.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(51.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                GoalAndAmount(
                    goalOrAmount = goal.toString(),
                    icon = R.drawable.ic_goal,
                    title = R.string.goal
                )
                GoalAndAmount(
                    goalOrAmount = amount.toString(),
                    icon = R.drawable.ic_amount_saved,
                    title = R.string.amount_saved,
                    color = FinanceTheme.mainGreen
                )
            }
            Goals(
                title = titleGoals,
                percent = percent,
                icon = icon,
            )
        }
        PercentAndExpense(
            monthlyBudget = monthlyBudget,
            percent = percent
        )
    }
}

@Composable
fun PercentAndExpense(
    modifier: Modifier = Modifier,
    monthlyBudget: Double,
    percent: Int,
    backColor: Color = MaterialTheme.colorScheme.surface,
    colorPercent: Color = MaterialTheme.colorScheme.inversePrimary
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        PercentBar(
            monthlyBudget = monthlyBudget,
            percent = percent,
            backColor = backColor,
            colorPercent = colorPercent
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CheckBoxItem(
                isSelected = true,
                onSelected = {},
                sizeBoxIcon = 11.dp,
                sizeIcon = DpSize(6.dp, 5.dp)
            )
            Text(
                text = stringResource(R.string.thirty_percent_expense),
                color = MaterialTheme.colorScheme.onPrimary,
                style = FinanceMTypography.bodySmall
            )
        }
    }
}

@Composable
fun PercentBar(
    modifier: Modifier = Modifier,
    monthlyBudget: Double,
    percent: Int,
    backColor: Color = MaterialTheme.colorScheme.surface,
    colorPercent: Color = MaterialTheme.colorScheme.inversePrimary
) {

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .background(
                backColor,
                RoundedCornerShape(13.5.dp)
            )
    ) {
        val fullWidthPx = maxWidth.value
        val remainingPercent = (100 - percent).coerceIn(0, 100)
        val greenWidthDp = (fullWidthPx * remainingPercent) / 100f
        if (percent > 0) {
            Text(
                text = "$percent%",
                color = MaterialTheme.colorScheme.onTertiaryContainer,
                style = FinanceMTypography.labelSmall,
                modifier = Modifier.padding(
                    top = 5.dp,
                    start = if (percent <= 10) 10.dp else 21.dp,
                    bottom = 6.dp
                )
            )
        }
        Box(
            modifier = Modifier
                .width(greenWidthDp.dp)
                .align(Alignment.CenterEnd)
                .background(
                    colorPercent,
                    RoundedCornerShape(13.5.dp)
                ),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text(
                text = String.format("%.2f", monthlyBudget),
                color = MaterialTheme.colorScheme.onTertiaryContainer,
                style = FinanceMTypography.labelMedium,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(
                        top = 5.dp,
                        end = 21.dp,
                        bottom = 6.dp
                    )
            )
        }
    }
}

@Composable
fun GoalAndAmount(
    modifier: Modifier = Modifier,
    goalOrAmount: String,
    title: Int,
    color: Color = MaterialTheme.colorScheme.outline,
    icon: Int
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row {
            Icon(
                imageVector = ImageVector.vectorResource(icon),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(modifier = Modifier.width(3.dp))
            Text(
                text = stringResource(title),
                color = MaterialTheme.colorScheme.onPrimary,
                style = FinanceMTypography.bodySmall
            )
        }
        Text(
            text = goalOrAmount,
            color = color,
            style = FinanceMTypography.titleLarge,
            modifier = Modifier
                .padding(start = 16.dp)
        )
    }
}