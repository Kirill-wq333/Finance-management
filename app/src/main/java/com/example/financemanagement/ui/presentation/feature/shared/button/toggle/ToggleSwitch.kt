package com.example.financemanagement.ui.presentation.feature.shared.button.toggle

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
private fun PreviewToggleSwitch() {
    var isSelected by remember { mutableStateOf(false) }

        ToggleSwitch(
            modifier = Modifier.padding(100.dp),
            isSelected = isSelected,
            onSelected = {isSelected = !isSelected}
        )
}

@Composable
fun ToggleSwitch(
    modifier: Modifier = Modifier,
    isSelected: Boolean,
    onSelected: () -> Unit
) {
    val color = if (isSelected) FinanceTheme.mainGreen.copy(0.51f) else FinanceTheme.mainGreen
    val background by animateColorAsState(
        targetValue = color,
        animationSpec = tween(500)
    )


    val paddingLeft by animateDpAsState(
        targetValue = if (isSelected) 17.dp else 2.dp,
        animationSpec = tween(700)
    )

    val paddingRight by animateDpAsState(
        targetValue = if (isSelected) 2.dp else 17.dp,
        animationSpec = tween(700)
    )

    Box(
        modifier = modifier
            .size(31.dp, 15.dp)
            .background(
                color = background,
                shape = RoundedCornerShape(100.dp)
            )
            .clickable(
                onClick = onSelected,
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            )
    ) {
        Box(
            modifier = Modifier
                .padding(
                    top = 1.5.dp,
                    start = paddingLeft,
                    bottom = 1.5.dp,
                    end = paddingRight
                )
                .size(12.dp)
                .background(
                    color = Color.White,
                    shape = CircleShape
                )
        )
    }
}