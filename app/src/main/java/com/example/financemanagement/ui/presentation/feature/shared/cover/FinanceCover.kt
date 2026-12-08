package com.example.financemanagement.ui.presentation.feature.shared.cover

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.navigation.NavHostController
import com.example.financemanagement.ui.presentation.feature.shared.header.FinanceHeader
import com.example.financemanagement.ui.theme.FinanceMTypography

@Composable
fun FinanceCover(
    modifier: Modifier = Modifier,
    modifierHeader: Modifier = Modifier,
    content: @Composable () -> Unit,
    styleText: TextStyle = FinanceMTypography.titleMedium,
    navController: NavHostController,
    visibleNotification: Boolean = true,
    visibleBtnBack: Boolean = true,
    textHeader: String
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.onSecondary),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        FinanceHeader(
            modifier = modifierHeader,
            textHeader = textHeader,
            navController = navController,
            styleText = styleText,
            visibleNotification = visibleNotification,
            visibleBtnBack = visibleBtnBack
        )
        ContentCover(
            content = content,
        )
    }
}