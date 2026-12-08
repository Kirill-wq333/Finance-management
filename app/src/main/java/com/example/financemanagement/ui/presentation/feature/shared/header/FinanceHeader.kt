package com.example.financemanagement.ui.presentation.feature.shared.header

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.approutes.AppRoutes
import com.example.financemanagement.ui.presentation.feature.shared.button.categories.CategoriesItem
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceTheme

@Composable
fun FinanceHeader(
    modifier: Modifier = Modifier,
    textHeader: String,
    styleText: TextStyle = FinanceMTypography.titleMedium,
    navController: NavHostController,
    visibleNotification: Boolean = true,
    visibleBtnBack: Boolean = true
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
    ) {
        if (visibleBtnBack) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.ic_chevron_left),
                contentDescription = null,
                tint = FinanceTheme.backLightMode,
                modifier = Modifier
                    .clickable(
                        onClick = { navController.popBackStack() },
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                    )
                    .align(Alignment.CenterStart)
            )
        }
        Text(
            text = textHeader,
            color = MaterialTheme.colorScheme.outline,
            style = styleText,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.Center)
        )
        if (visibleNotification) {
            CategoriesItem(
                icon = R.drawable.ic_notification,
                backColor = FinanceTheme.lightGreen,
                sizeIcon = DpSize(14.57.dp, 18.86.dp),
                padding = PaddingValues(
                    top = 5.14.dp,
                    end = 7.71.dp,
                    bottom = 6.dp,
                    start = 7.71.dp
                ),
                onClick = { navController.navigate(AppRoutes.NOTIFICATION) },
                tint = FinanceTheme.lettersAndIcons,
                modifier = Modifier.align(Alignment.CenterEnd)
            )
        }
    }
}