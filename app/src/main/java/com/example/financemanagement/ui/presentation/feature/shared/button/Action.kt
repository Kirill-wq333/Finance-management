package com.example.financemanagement.ui.presentation.feature.shared.button

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.financemanagement.R
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceTheme

@Composable
fun Action(
    modifier: Modifier = Modifier,
    btnModifier: Modifier = Modifier,
    firstBtnText: Int,
    secondBtnText: Int = R.string.btn_cancel,
    onFirstClickBtn: () -> Unit,
    onSecondClickBtn: () -> Unit,
    spacer: Dp = 11.dp
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(spacer)
    ) {
        FinanceButton(
            modifier = btnModifier,
            text = stringResource(firstBtnText),
            colorButton = FinanceTheme.mainGreen,
            style = FinanceMTypography.bodySmall,
            onClick = onFirstClickBtn
        )
        FinanceButton(
            modifier = btnModifier,
            text = stringResource(secondBtnText),
            colorButton = FinanceTheme.lightGreen,
            style = FinanceMTypography.bodySmall,
            onClick = onSecondClickBtn
        )
    }
}