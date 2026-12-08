package com.example.financemanagement.ui.presentation.feature.shared.button.checkbox

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.example.financemanagement.R
import com.example.financemanagement.ui.theme.FinanceManagementTheme
import com.example.financemanagement.ui.theme.FinanceTheme

@Preview
@Composable
private fun CheckBoxPrev() {

    var isSelected by remember { mutableStateOf(false) }
    FinanceManagementTheme() {
        Box(modifier = Modifier.background(Color.White)) {
            CheckBoxItem(
                isSelected = isSelected,
                onSelected = {isSelected = !isSelected}
            )
        }
    }
}

@Composable
fun CheckBoxItem(
    modifier: Modifier = Modifier,
    isSelected: Boolean,
    onSelected: () -> Unit,
    sizeBoxIcon: Dp = 18.dp,
    sizeIcon: DpSize = DpSize(10.dp, 8.dp)
) {

    Box(
        modifier = modifier
            .size(sizeBoxIcon)
            .clickable(onClick = onSelected)
            .border(
                width = 1.64.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(4.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.ic_check),
            contentDescription = null,
            tint = if (isSelected) MaterialTheme.colorScheme.outline else Color.Transparent,
            modifier = Modifier
                .size(sizeIcon)
        )
    }
}