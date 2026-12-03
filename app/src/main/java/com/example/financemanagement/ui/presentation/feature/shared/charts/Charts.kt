package com.example.financemanagement.ui.presentation.feature.shared.charts

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.internal.ComposableFunction0
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
    FinanceManagementTheme() {
        val data = remember {
            listOf(
                BarGroup("Mon", listOf(
                    BarValue(4000f, Color(0xFF10B981)),   // зелёный
                    BarValue(8000f, Color(0xFF3B82F6))    // синий
                )),
                BarGroup("Tue", listOf(
                    BarValue(1000f, Color(0xFF10B981)),
                    BarValue(3000f, Color(0xFF3B82F6))
                )),
                BarGroup("Wed", listOf(
                    BarValue(8000f, Color(0xFF10B981)),
                    BarValue(3000f, Color(0xFF3B82F6))
                )),
                BarGroup("Thu", listOf(
                    BarValue(500f, Color(0xFF10B981)),
                    BarValue(5000f, Color(0xFF3B82F6))
                )),
                BarGroup("Fri", listOf(
                    BarValue(10500f, Color(0xFF10B981)),
                    BarValue(9000f, Color(0xFF3B82F6))
                )),
                BarGroup("Sat", listOf(
                    BarValue(1500f, Color(0xFF10B981)),
                    BarValue(300f, Color(0xFF3B82F6))
                )),
                BarGroup("Sun", listOf(
                    BarValue(1000f, Color(0xFF10B981)),
                    BarValue(6000f, Color(0xFF3B82F6))
                ))
            )
        }

        Surface(
            modifier = Modifier.padding(16.dp)
        ) {
            Column {
                Text(
                    text = "April Expenses",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                WeeklyBarChart(data = data)
            }
        } as @Composable ComposableFunction0<Unit>
    }
}

@Preview(showBackground = true, name = "Donut Chart — Light")
@Preview(
    showBackground = true,
    name = "Donut Chart — Dark",
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES,
    backgroundColor = 0xFF0E1411
)
@Composable
private fun CategoryDonutChartPreview() {
    FinanceManagementTheme() {
        val slices = remember {
            listOf(
                CategorySlice("Groceries", 10f, Color(0xFF1E3A8A)),    // тёмно-синий
                CategorySlice("Food",      11f, Color(0xFF60A5FA)),    // светло-синий
                CategorySlice("Others",    79f, Color(0xFF3B82F6))     // средне-синий
            )
        }

        Surface(modifier = Modifier.padding(16.dp)) {
            CategoryDonutChart(
                slices = slices,
                centerLabel = "Total",
                centerValue = "$1,234"
            )
        }
    }
}

@Composable
fun WeeklyBarChart(
    data: List<BarGroup>,
    modifier: Modifier = Modifier,
    yAxisValues: List<Float> = listOf(1000f, 5000f, 10000f, 15000f),
    barColor1: Color = FinanceTheme.mainGreen,        // зелёный
    barColor2: Color = FinanceTheme.oceanBlueBtn,   // синий
    gridColor: Color = Color.Gray.copy(alpha = 0.2f)
) {
    val maxValue = yAxisValues.maxOrNull() ?: 15000f
    val textMeasurer = rememberTextMeasurer()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(220.dp)
    ) {
        // Y-axis labels слева
        Column(
            modifier = Modifier
                .width(36.dp)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.End
        ) {
            yAxisValues.forEach { value ->
                Text(
                    text = if (value >= 1000) "${(value / 1000).toInt()}k" else value.toInt().toString(),
                    style = TextStyle(fontSize = 10.sp, color = Color.Gray),
                    modifier = Modifier.padding(end = 4.dp)
                )
            }
        }

        // Chart area
        Canvas(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        ) {
            val leftPadding = 0f
            val bottomPadding = 24f   // место для X-axis labels
            val topPadding = 8f
            val chartWidth = size.width - leftPadding
            val chartHeight = size.height - bottomPadding - topPadding

            // Горизонтальные grid-линии
            yAxisValues.forEach { value ->
                val y = topPadding + chartHeight - (value / maxValue) * chartHeight
                drawLine(
                    color = gridColor,
                    start = Offset(leftPadding, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1f
                )
            }

            // Бары
            val groupCount = data.size
            if (groupCount == 0) return@Canvas

            val groupWidth = chartWidth / groupCount
            val barWidth = (groupWidth * 0.25f).coerceAtMost(20f)
            val barSpacing = 4f
            val groupInnerWidth = barWidth * 2 + barSpacing

            data.forEachIndexed { index, group ->
                val groupStart = leftPadding + index * groupWidth + (groupWidth - groupInnerWidth) / 2

                // Bar 1 (зелёный)
                val bar1Height = (group.bars.getOrElse(0) { BarValue(0f, barColor1) }.value / maxValue) * chartHeight
                drawRoundRect(
                    color = barColor1,
                    topLeft = Offset(groupStart, topPadding + chartHeight - bar1Height),
                    size = Size(barWidth, bar1Height),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(barWidth / 2, barWidth / 2)
                )

                // Bar 2 (синий)
                val bar2Height = (group.bars.getOrElse(1) { BarValue(0f, barColor2) }.value / maxValue) * chartHeight
                drawRoundRect(
                    color = barColor2,
                    topLeft = Offset(groupStart + barWidth + barSpacing, topPadding + chartHeight - bar2Height),
                    size = Size(barWidth, bar2Height),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(barWidth / 2, barWidth / 2)
                )

                // X-axis label
                val labelLayout = textMeasurer.measure(
                    text = group.label,
                    style = TextStyle(fontSize = 10.sp, color = Color.Gray)
                )
                drawText(
                    textLayoutResult = labelLayout,
                    topLeft = Offset(
                        leftPadding + index * groupWidth + (groupWidth - labelLayout.size.width) / 2,
                        size.height - bottomPadding + 4f
                    )
                )
            }
        }
    }
}


@Composable
fun CategoryDonutChart(
    slices: List<CategorySlice>,
    modifier: Modifier = Modifier,
    ringWidth: Float = 32f,
    centerLabel: String? = null,
    centerValue: String? = null
) {
    val total = slices.sumOf { it.value.toDouble() }.toFloat().coerceAtLeast(1f)

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Canvas(
            modifier = Modifier
                .size(180.dp)
        ) {
            val diameter = minOf(size.width, size.height) - ringWidth
            val topLeft = Offset(
                (size.width - diameter) / 2,
                (size.height - diameter) / 2
            )
            val arcSize = Size(diameter, diameter)

            var startAngle = -90f  // начинаем сверху
            slices.forEach { slice ->
                val sweepAngle = (slice.value / total) * 360f
                drawArc(
                    color = slice.color,
                    startAngle = startAngle,
                    sweepAngle = sweepAngle,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = ringWidth, cap = StrokeCap.Round)
                )
                startAngle += sweepAngle
            }
        }

        // Центральная подпись (если есть)
        if (centerLabel != null && centerValue != null) {
            Text(
                text = centerValue,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(text = centerLabel, fontSize = 12.sp, color = Color.Gray)
        }

        // Легенда
        Spacer(Modifier.height(16.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            slices.forEach { slice ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(slice.color, CircleShape)
                    )
                    Text(slice.label, fontSize = 12.sp)
                    Text(
                        "${((slice.value / total) * 100).toInt()}%",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

// Пример вызова — повторяет Group 438
@Composable
fun DonutChartPreview() {
    CategoryDonutChart(
        slices = listOf(
            CategorySlice("Groceries", 10f, Color(0xFF1E3A8A)),
            CategorySlice("Category 2", 11f, Color(0xFF60A5FA)),
            CategorySlice("Others", 79f, Color(0xFF3B82F6))
        )
    )
}