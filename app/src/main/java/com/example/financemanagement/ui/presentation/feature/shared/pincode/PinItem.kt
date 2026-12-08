package com.example.financemanagement.ui.presentation.feature.shared.pincode

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceTheme

@Composable
fun PinItem(
    modifier: Modifier = Modifier,
    pinCode: Int
) {
    Box(
        modifier = modifier
            .border(
                width = 2.98.dp,
                color = FinanceTheme.mainGreen,
                shape = CircleShape
            )
    ) {
        Text(
            text = pinCode.toString(),
            color = MaterialTheme.colorScheme.secondaryContainer,
            style = FinanceMTypography.bodyLarge,
            modifier = Modifier
                .padding(
                    vertical = 10.dp,
                    horizontal = 14.dp
                )
        )
    }
}