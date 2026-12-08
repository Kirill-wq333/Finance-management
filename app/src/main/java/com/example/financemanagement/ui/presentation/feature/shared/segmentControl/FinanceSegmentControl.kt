package com.example.financemanagement.ui.presentation.feature.shared.segmentControl

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceTheme
import kotlin.math.roundToInt

@Preview
@Composable
private fun PrevFinanceSegmentControl() {
    var segment by remember { mutableIntStateOf(0) }

    Column() {
        FinanceSegmentControl(
            options = listOf("Вход", "Регистрация"),
            selectedIndex = segment,
            onSelectedChanged = { segment = it }
        )

        HelpFinanceSegmentControl(
            options = listOf("Вход", "Регистрация", "account"),
            selectedIndex = segment,
            onSelectedChanged = { segment = it }
        )
    }
}

@Composable
fun FinanceSegmentControl(
    modifier: Modifier = Modifier,
    options: List<String>,
    selectedIndex: Int,
    topPadding: Dp = 5.dp,
    bottomPadding: Dp = 5.dp,
    onSelectedChanged: (Int) -> Unit,
) {
    val itemCount = options.size
    val density = LocalDensity.current

    var itemWidth by remember { mutableFloatStateOf(0f) }
    var dragTargetIndex by remember { mutableIntStateOf(selectedIndex) }
    var dragOffset by remember { mutableFloatStateOf(0f) }
    var isDragging by remember { mutableStateOf(false) }

    LaunchedEffect(selectedIndex) {
        if (!isDragging) {
            dragTargetIndex = selectedIndex
        }
    }

    val animatedOffset by animateFloatAsState(
        targetValue = dragTargetIndex * itemWidth,
        animationSpec = if (!isDragging) tween(durationMillis = 250, easing = FastOutSlowInEasing) else snap()
    )

    val indicatorOffset = if (isDragging) {
        (dragTargetIndex * itemWidth + dragOffset).coerceIn(0f, itemWidth * (itemCount - 1))
    } else {
        animatedOffset
    }

    val startPadding = when (options.size) {
        4 -> 3.5.dp
        3 -> 12.5.dp
        else -> 6.5.dp
    }

    val endPadding = when (options.size) {
        4 -> 3.5.dp
        3 -> 12.5.dp
        else -> 6.5.dp
    }

    val verticalPaddingText = when (options.size){
        4 -> 16.dp
        3 -> 16.dp
        else -> 16.5.dp
    }

    val horizontalArrangement = when (options.size){
        4 -> 10.dp
        3 -> 24.dp
        else -> 13.dp
    }
    
    Box(
        modifier = modifier
            .background(
                color = FinanceTheme.greenBar,
                shape = RoundedCornerShape(22.dp)
            )
            .fillMaxWidth(),
    ) {
        Box(
            modifier = Modifier
                .padding(
                    top = topPadding,
                    start = startPadding,
                    end = endPadding,
                    bottom = bottomPadding
                )
        ) {
            Box(
                modifier = Modifier
                    .offset { IntOffset(indicatorOffset.roundToInt(), 0) }
                    .height(50.dp)
                    .width(with(density) { itemWidth.toDp() })
                    .background(
                        color = FinanceTheme.mainGreen,
                        shape = RoundedCornerShape(19.dp)
                    )
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.Center)
                    .onGloballyPositioned { layoutCoordinates ->
                        itemWidth = layoutCoordinates.size.width.toFloat() / itemCount
                    }
                    .pointerInput(Unit) {
                        detectHorizontalDragGestures(
                            onDragStart = {
                                isDragging = true
                            },
                            onDragEnd = {
                                isDragging = false
                                dragOffset = 0f
                                if (dragTargetIndex != selectedIndex) {
                                    onSelectedChanged(dragTargetIndex)
                                }
                            },
                            onDragCancel = {
                                isDragging = false
                                dragOffset = 0f
                                dragTargetIndex = selectedIndex
                            },
                            onHorizontalDrag = { _, dragAmount ->
                                dragOffset += dragAmount
                                val dragThreshold = itemWidth / 3f

                                when {
                                    dragOffset > dragThreshold && dragTargetIndex < itemCount - 1 -> {
                                        dragTargetIndex++
                                        dragOffset -= itemWidth
                                    }
                                    dragOffset < -dragThreshold && dragTargetIndex > 0 -> {
                                        dragTargetIndex--
                                        dragOffset += itemWidth
                                    }
                                }
                                onSelectedChanged(dragTargetIndex)
                            }
                        )
                    },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(horizontalArrangement)
            ) {
                options.forEachIndexed { index, option ->
                    val indicatorStart = if (isDragging) {
                        dragTargetIndex * itemWidth + dragOffset
                    } else {
                        dragTargetIndex * itemWidth
                    }
                    val indicatorEnd = indicatorStart + itemWidth

                    val itemStart = index * itemWidth
                    val itemEnd = itemStart + itemWidth

                    val overlapStart = maxOf(indicatorStart, itemStart)
                    val overlapEnd = minOf(indicatorEnd, itemEnd)
                    val overlapWidth = maxOf(0f, overlapEnd - overlapStart)
                    val overlapFraction = (overlapWidth / itemWidth).coerceIn(0f, 1f)

                    val activeColor = FinanceTheme.backDarkMode
                    val inactiveColor = MaterialTheme.colorScheme.tertiary

                    val colorText = lerp(inactiveColor, activeColor, overlapFraction)

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                if (!isDragging) {
                                    dragTargetIndex = index
                                    onSelectedChanged(index)
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = option,
                            color = colorText,
                            style = FinanceMTypography.bodySmall,
                            modifier = Modifier.padding(vertical = verticalPaddingText)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HelpFinanceSegmentControl(
    modifier: Modifier = Modifier,
    options: List<String>,
    selectedIndex: Int,
    onSelectedChanged: (Int) -> Unit,
) {
    val itemCount = options.size
    val density = LocalDensity.current

    var itemWidth by remember { mutableFloatStateOf(0f) }
    var dragTargetIndex by remember { mutableIntStateOf(selectedIndex) }
    var dragOffset by remember { mutableFloatStateOf(0f) }
    var isDragging by remember { mutableStateOf(false) }

    LaunchedEffect(selectedIndex) {
        if (!isDragging) {
            dragTargetIndex = selectedIndex
        }
    }

    val animatedOffset by animateFloatAsState(
        targetValue = dragTargetIndex * itemWidth,
        animationSpec = if (!isDragging) tween(durationMillis = 250, easing = FastOutSlowInEasing) else snap()
    )

    val indicatorOffset = if (isDragging) {
        (dragTargetIndex * itemWidth + dragOffset).coerceIn(0f, itemWidth * (itemCount - 1))
    } else {
        animatedOffset
    }


    Box(
        modifier = modifier
            .background(
                color = FinanceTheme.greenBar,
                shape = RoundedCornerShape(10.dp)
            )
            .fillMaxWidth(),
    ) {
        Box(
            modifier = Modifier
                .padding(
                    vertical = 3.dp,
                    horizontal = 8.dp
                )
        ) {
            Box(
                modifier = Modifier
                    .offset { IntOffset(indicatorOffset.roundToInt(), 0) }
                    .height(31.dp)
                    .width(with(density) { itemWidth.toDp() })
                    .background(
                        color = FinanceTheme.mainGreen,
                        shape = RoundedCornerShape(19.dp)
                    )
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.Center)
                    .onGloballyPositioned { layoutCoordinates ->
                        itemWidth = layoutCoordinates.size.width.toFloat() / itemCount
                    }
                    .pointerInput(Unit) {
                        detectHorizontalDragGestures(
                            onDragStart = {
                                isDragging = true
                            },
                            onDragEnd = {
                                isDragging = false
                                dragOffset = 0f
                                if (dragTargetIndex != selectedIndex) {
                                    onSelectedChanged(dragTargetIndex)
                                }
                            },
                            onDragCancel = {
                                isDragging = false
                                dragOffset = 0f
                                dragTargetIndex = selectedIndex
                            },
                            onHorizontalDrag = { _, dragAmount ->
                                dragOffset += dragAmount
                                val dragThreshold = itemWidth / 3f

                                when {
                                    dragOffset > dragThreshold && dragTargetIndex < itemCount - 1 -> {
                                        dragTargetIndex++
                                        dragOffset -= itemWidth
                                    }
                                    dragOffset < -dragThreshold && dragTargetIndex > 0 -> {
                                        dragTargetIndex--
                                        dragOffset += itemWidth
                                    }
                                }
                                onSelectedChanged(dragTargetIndex)
                            }
                        )
                    },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                options.forEachIndexed { index, option ->
                    val indicatorStart = if (isDragging) {
                        dragTargetIndex * itemWidth + dragOffset
                    } else {
                        dragTargetIndex * itemWidth
                    }
                    val indicatorEnd = indicatorStart + itemWidth

                    val itemStart = index * itemWidth
                    val itemEnd = itemStart + itemWidth

                    val overlapStart = maxOf(indicatorStart, itemStart)
                    val overlapEnd = minOf(indicatorEnd, itemEnd)
                    val overlapWidth = maxOf(0f, overlapEnd - overlapStart)
                    val overlapFraction = (overlapWidth / itemWidth).coerceIn(0f, 1f)

                    val activeColor = FinanceTheme.backDarkMode
                    val inactiveColor = MaterialTheme.colorScheme.tertiary

                    val colorText = lerp(inactiveColor, activeColor, overlapFraction)

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                if (!isDragging) {
                                    dragTargetIndex = index
                                    onSelectedChanged(index)
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = option,
                            color = colorText,
                            style = FinanceMTypography.bodySmall,
                            modifier = Modifier.padding(vertical = 6.5.dp, horizontal = 5.5.dp)
                        )
                    }
                }
            }
        }
    }
}