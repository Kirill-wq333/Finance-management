package com.example.financemanagement.ui.presentation.feature.shared.floatLabel

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.financemanagement.R
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceManagementTheme
import com.example.financemanagement.ui.theme.FinanceTheme

@Preview
@Composable
private fun PreviewBalanceInformation() {
    FinanceManagementTheme() {
        Box(Modifier.background(MaterialTheme.colorScheme.primary)) {
            BalanceInformation(
                percent = 15,
                monthlyBudget = 124.34,
                totalBalance = 2352.45,
                totalExpense = 1455.52
            )
        }
    }
}

@Composable
fun BalanceInformation(
    modifier: Modifier = Modifier,
    percent: Int,
    monthlyBudget: Double,
    totalBalance: Double,
    totalExpense: Double
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Total(
                total = R.string.total_balance,
                icon = R.drawable.ic_goal,
                money = totalBalance,
                colorMoney = FinanceTheme.backLightMode
            )
            VerticalDivider(
                modifier = Modifier.height(42.dp),
                color = MaterialTheme.colorScheme.onSurface
            )
            Total(
                total = R.string.total_expense,
                icon = R.drawable.ic_amount_saved,
                money = totalExpense
            )
        }
        PercentAndExpense(
            colorPercent = FinanceTheme.backLightMode,
            backColor = FinanceTheme.secondaryDarkMode,
            monthlyBudget = monthlyBudget,
            percent = percent
        )
    }
}

@Composable
fun Total(
    money: Double,
    icon: Int,
    total: Int,
    colorMoney: Color = FinanceTheme.oceanBlueBtn
) {
    Column(
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(icon),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.scrim,
                modifier = Modifier.size(12.dp)
            )
            Text(
                text = stringResource(total),
                color = MaterialTheme.colorScheme.scrim,
                style = FinanceMTypography.labelSmall
            )
        }
        Text(
            text = money.toString(),
            color = colorMoney,
            style = FinanceMTypography.titleLarge
        )
    }
}