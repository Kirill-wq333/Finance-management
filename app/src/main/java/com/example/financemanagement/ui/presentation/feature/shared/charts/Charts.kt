package com.example.financemanagement.ui.presentation.feature.shared.charts

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.internal.ComposableFunction0
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.ui.feature.analytics.model.WeekItem
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.feature.shared.button.categories.CategoriesItem
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceManagementTheme
import com.example.financemanagement.ui.theme.FinanceTheme

@Preview(showBackground = true, name = "Weekly Bar Chart — Light")
@Preview(
    showBackground = true,
    name = "Weekly Bar Chart — Dark",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES,
    backgroundColor = 0xFF0E1411
)
@Composable
private fun WeeklyBarChartPreview() {
    val mock = listOf(
        WeekItem("1st W", income = 2000.0, expense = 1000.0, net = 1000.0),
        WeekItem("2nd W", income = 4000.0, expense = 1000.0, net = 3000.0),
        WeekItem("3rd W", income = 7000.0, expense = 2000.0, net = 5000.0),
        WeekItem("4th W", income = 5000.0, expense = 3000.0, net = 2000.0)
    )
    Chart(
        nameChart = "April Expenses",
        data = mock
    )
}

@Composable
fun Chart(
    modifier: Modifier = Modifier,
    nameChart: String,
    data: List<WeekItem>,
) {



    Column(
        modifier = modifier
            .background(
                color = FinanceTheme.lightGreen,
                shape = RoundedCornerShape(50.dp)
            )
            .padding(
                top = 16.dp,
                end = 29.74.dp,
                bottom = 25.dp,
                start = 29.dp
            )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = nameChart,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            Row(horizontalArrangement = Arrangement.spacedBy(3.74.dp)) {
                CategoriesItem(
                    icon = R.drawable.ic_search,
                    tint = FinanceTheme.lettersAndIcons,
                    shape = RoundedCornerShape(12.45.dp),
                    padding = PaddingValues(
                        top = 7.dp,
                        end = 8.26.dp,
                        bottom = 7.dp,
                        start = 8.dp
                    ),
                    sizeIcon = DpSize(17.93.dp, 15.85.dp)
                )
                CategoriesItem(
                    icon = R.drawable.ic_calendar,
                    tint = FinanceTheme.lettersAndIcons,
                    shape = RoundedCornerShape(12.45.dp),
                    padding = PaddingValues(
                        top = 6.79.dp,
                        end = 6.98.dp,
                        bottom = 7.36.dp,
                        start = 7.36.dp
                    ),
                    sizeIcon = DpSize(17.93.dp, 15.85.dp)
                )
            }
        }
        Spacer(Modifier.height(16.dp))
        WeeklyBarChart(
            data = listOf(
                WeekItem("1st W", income = 2000.0, expense = 1000.0, net = 1000.0),
                WeekItem("2nd W", income = 4000.0, expense = 1000.0, net = 3000.0),
                WeekItem("3rd W", income = 7000.0, expense = 2000.0, net = 5000.0),
                WeekItem("4th W", income = 5000.0, expense = 3000.0, net = 2000.0)
            )
        )
    }
}


@Composable
fun WeeklyBarChart(
    data: List<WeekItem>,                              // ← доменная модель вместо BarGroup
    modifier: Modifier = Modifier,
    yAxisValues: List<Float> = listOf(1000f, 5000f, 10000f, 15000f),
) {
    val maxValue = yAxisValues.maxOrNull() ?: 15000f
    val textMeasurer = rememberTextMeasurer()
    val density = LocalDensity.current

    // Конвертируем Dp в пиксели
    val lineSpacingPx = with(density) { 33.dp.toPx() }
    val labelSpacingPx = with(density) { 16.dp.toPx() }
    val topPaddingPx = with(density) { 8.dp.toPx() }

    // Считаем высоты:
    // - topPadding (8.dp) сверху
    // - gridHeight = (количество линий) × lineSpacing
    //   ↑ ВАЖНО: теперь (size), а не (size - 1), потому что
    //   от baseline до первой линии тоже 33.dp
    // - labelSpacing (16.dp) под X-labels
    val gridHeightPx = lineSpacingPx * yAxisValues.size
    val totalHeightPx = topPaddingPx + gridHeightPx + labelSpacingPx
    val totalHeightDp = with(density) { totalHeightPx.toDp() }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(totalHeightDp)
    ) {
        // Y-axis labels слева
        // Arrangement.SpaceBetween → первая (max) сверху, последняя (min) снизу
        Column(
            modifier = Modifier
                .width(36.dp)
                .height(totalHeightDp),
            verticalArrangement = Arrangement.spacedBy(15.dp),
            horizontalAlignment = Alignment.End
        ) {
            yAxisValues.forEach { value ->
                Text(
                    text = if (value >= 1000) "${(value / 1000).toInt()}k"
                    else value.toInt().toString(),
                    color = FinanceTheme.lightBlueBtn,
                    style = FinanceMTypography.labelLarge
                )
            }
        }

        // Chart area
        Canvas(
            modifier = Modifier
                .weight(1f)
                .height(totalHeightDp)
        ) {
            val leftPadding = 0f
            val topPadding = topPaddingPx
            val chartWidth = size.width - leftPadding
            // baseline = внизу сетки (после всех линий)
            val baselineY = topPadding + gridHeightPx

            // === 1. ПУНКТИРНЫЕ grid-линии ===
            // Первая линия (max value) = на lineSpacingPx ниже от верха
            // Последняя (min value, обычно 0) = на baseline
            yAxisValues.forEachIndexed { index, value ->
                // Каждая линия на index * lineSpacingPx ниже верха Canvas
                val y = topPadding + index * lineSpacingPx

                val dashedPath = Path().apply {
                    moveTo(leftPadding, y)
                    lineTo(size.width, y)
                }
                drawPath(
                    path = dashedPath,
                    color = FinanceTheme.lightBlueBtn,
                    style = Stroke(
                        width = 1f,
                        pathEffect = PathEffect.dashPathEffect(
                            intervals = floatArrayOf(8f, 8f),
                            phase = 0f
                        )
                    )
                )
            }

            // === 2. ЧЁРНАЯ BASELINE ПОД СТОЛБАМИ ===
            drawLine(
                color = FinanceTheme.greenBar,
                start = Offset(leftPadding, baselineY),
                end = Offset(size.width, baselineY),
                strokeWidth = 1.5f
            )

            // === 3. СТОЛБЫ (от baseline вверх) ===
            val groupCount = data.size
            if (groupCount == 0) return@Canvas

            val groupWidth = chartWidth / groupCount
            val barWidth = (groupWidth * 0.25f).coerceAtMost(20f)
            val barSpacing = 4f
            val groupInnerWidth = barWidth * 2 + barSpacing

            data.forEachIndexed { index, weekItem ->
                val groupStart = leftPadding + index * groupWidth +
                        (groupWidth - groupInnerWidth) / 2

                // Bar 1 (зелёный = income) — низ на baseline, растёт ВВЕРХ
                val bar1Height = (weekItem.income.toFloat() / maxValue) * gridHeightPx
                drawRoundRect(
                    color = FinanceTheme.mainGreen,
                    topLeft = Offset(groupStart, baselineY - bar1Height),
                    size = Size(barWidth, bar1Height.coerceAtLeast(2f)),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(barWidth / 2, barWidth / 2)
                )

                // Bar 2 (синий = expense) — низ на baseline, растёт ВВЕРХ
                val bar2Height = (weekItem.expense.toFloat() / maxValue) * gridHeightPx
                drawRoundRect(
                    color = FinanceTheme.oceanBlueBtn,
                    topLeft = Offset(groupStart + barWidth + barSpacing, baselineY - bar2Height),
                    size = Size(barWidth, bar2Height.coerceAtLeast(2f)),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(barWidth / 2, barWidth / 2)
                )

                // === 4. X-LABEL под baseline ===
                val labelLayout = textMeasurer.measure(
                    text = weekItem.label,
                    style = TextStyle(fontSize = 10.sp, color = Color.Gray)
                )
                drawText(
                    textLayoutResult = labelLayout,
                    topLeft = Offset(
                        leftPadding + index * groupWidth +
                                (groupWidth - labelLayout.size.width) / 2,
                        baselineY + 4f
                    )
                )
            }
        }
    }
}


