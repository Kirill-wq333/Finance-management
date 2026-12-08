package com.example.financemanagement.ui.presentation.feature.shared.button.radio

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.financemanagement.ui.theme.FinanceTheme

@Preview
@Composable
private fun PreviewRadioBtn() {
    var isSelected by remember { mutableStateOf(false) }

    RadioButton(
        isSelected = isSelected
    ) { isSelected = !isSelected }
}

@Composable
fun RadioButton(
    modifier: Modifier = Modifier,
    isSelected: Boolean,
    onSelected: () -> Unit
) {
    Box(
        modifier = modifier
            .clickable(
                onClick = onSelected,
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            )
            .border(
                width = 1.dp,
                color = FinanceTheme.mainGreen,
                shape = CircleShape
            )
    ) {
        Box(
            modifier = Modifier
                .padding(4.dp)
                .size(12.dp)
                .background(
                    color = if (isSelected) FinanceTheme.mainGreen else Color.Transparent,
                    shape = CircleShape
                )
                .border(
                    width = if (isSelected) 1.dp else 0.dp,
                    color = FinanceTheme.mainGreen,
                    shape = CircleShape
                )
        )
    }
}