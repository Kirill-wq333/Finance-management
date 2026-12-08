package com.example.financemanagement.ui.presentation.feature.shared.floatLabel

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.feature.shared.statistics.SmallGoals
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceManagementTheme
import com.example.financemanagement.ui.theme.FinanceTheme

@Preview
@Composable
private fun PreviewSavingOnGoalsInformation() {
    FinanceManagementTheme() {
        SavingsOnGoalsInformation(
            percent = 20,
            upNameCategory = "Revenue",
            upIcon = R.drawable.ic_money,
            upMoney = 2352.56,
            downNameCategory = "Food",
            downIcon = R.drawable.ic_food,
            downMoney = -214.34
        )
    }
}

@Composable
fun SavingsOnGoalsInformation(
    modifier: Modifier = Modifier,
    percent: Int,
    upNameCategory: String,
    upIcon: Int,
    upMoney: Double,
    downNameCategory: String,
    downIcon: Int,
    downMoney: Double
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(170.dp)
            .background(
                color = FinanceTheme.mainGreen,
                shape = RoundedCornerShape(31.dp)
            )
            .padding(
                top = 22.dp,
                end = 24.dp,
                bottom = 22.dp,
                start = 36.dp
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SmallGoals(
            title = R.string.saving_on_goals,
            percent = percent,
            icon = R.drawable.ic_car,
        )
        Spacer(modifier = Modifier.width(33.dp))
        VerticalDivider(color = MaterialTheme.colorScheme.onSurface)
        Spacer(modifier = Modifier.width(18.dp))
        Column() {
            CategoryLastWeek(
                icon = upIcon,
                categoryLastWeek = upNameCategory,
                money = upMoney
            )
            Spacer(modifier = Modifier.height(11.dp))
            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(13.dp))
            CategoryLastWeek(
                icon = downIcon,
                categoryLastWeek = downNameCategory,
                money = downMoney
            )
        }
    }
}

@Composable
fun CategoryLastWeek(
    modifier: Modifier = Modifier,
    icon: Int,
    money: Double,
    categoryLastWeek: String
) {
    Row(
        modifier = Modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(icon),
            contentDescription = null,
            modifier = modifier.height(30.dp)
        )
        Column(
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = stringResource(R.string.category_last_week, categoryLastWeek),
                color = FinanceTheme.backDarkMode,
                style = FinanceMTypography.labelSmall
            )
            Text(
                text = money.toString(),
                color = FinanceTheme.backDarkMode,
                style = FinanceMTypography.bodySmall
            )
        }
    }
}