package com.example.financemanagement.ui.presentation.feature.shared.button

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.financemanagement.R
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceManagementTheme
import com.example.financemanagement.ui.theme.FinanceTheme

@Preview
@Composable
private fun PreviewButtonTransaction() {

    var incomeSelected by remember { mutableStateOf(false) }
    var expenseSelected by remember { mutableStateOf(false) }



    FinanceManagementTheme() {
        Row() {
            ButtonTransaction(
                icon = R.drawable.ic_income,
                isSelected = incomeSelected,
                onClick = { incomeSelected = !incomeSelected },
                nameTransaction = "Income",
                moneyTransaction = 2523.54
            )
            Spacer(modifier = Modifier.width(15.dp))
            ButtonTransaction(
                icon = R.drawable.ic_expense,
                isSelected = expenseSelected,
                onClick = { expenseSelected = !expenseSelected },
                nameTransaction = "Expense",
                moneyTransaction = 423.34
            )
        }
    }
}

@Composable
fun ButtonTransaction(
    modifier: Modifier = Modifier,
    icon: Int,
    isSelected: Boolean,
    nameTransaction: String,
    moneyTransaction: Double,
    onClick: () -> Unit
){
    val background = if (isSelected) FinanceTheme.oceanBlueBtn
    else FinanceTheme.backLightMode

    val tint = when{
        icon == R.drawable.ic_expense && !isSelected -> FinanceTheme.oceanBlueBtn
        isSelected -> FinanceTheme.backLightMode
        else -> FinanceTheme.mainGreen
    }

    val colorMoney = when{
        icon == R.drawable.ic_expense && !isSelected -> FinanceTheme.oceanBlueBtn
        isSelected -> FinanceTheme.backLightMode
        else -> FinanceTheme.lettersAndIcons
    }

    Column(
        modifier = modifier
            .background(
                color = background,
                shape = RoundedCornerShape(15.dp)
            )
            .clickable(
                onClick = onClick,
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            )
            .padding(
                top = 16.dp,
                end = 37.dp,
                bottom = 13.dp,
                start = 38.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(icon),
            contentDescription = null,
            tint = tint
        )
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = nameTransaction,
            color = if (isSelected) FinanceTheme.backLightMode
            else FinanceTheme.lettersAndIcons,
            style = FinanceMTypography.bodySmall
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = "$$moneyTransaction",
            color = colorMoney,
            style = FinanceMTypography.titleMedium
        )
    }
}