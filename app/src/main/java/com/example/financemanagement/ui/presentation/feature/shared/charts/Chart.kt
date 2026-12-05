package com.example.financemanagement.ui.presentation.feature.shared.charts

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.ui.feature.analytics.model.CategoryStat
import kotlin.math.cos
import kotlin.math.sin
import androidx.core.graphics.toColorInt

data class PieSegment(
    val label: String,
    val value: Float,      // Процент (например, 79f, 11f, 10f)
    val color: Color
)

@Preview
@Composable
fun MyChartScreen() {
    val chartData = listOf(
        PieSegment(label = "Groceries", value = 10f, color = Color(0xFF0055FF)), // Темно-синий
        PieSegment(label = "Others", value = 30f, color = Color(0xFF6CB4FF)),    // Голубой
        PieSegment(label = "Main", value = 60f, color = Color(0xFF3399FF))       // Ярко-синий
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        SemiCirclePieChart(
            items = listOf(
                CategoryStat(
                    id = 1,
                    name = "Groceries",
                    icon = "groceries",
                    color = "#1E3A8A",
                    count = 5,
                    total = 500,
                    percent = 10
                ),
                CategoryStat(
                    id = 2,
                    name = "Food",
                    icon = "food",
                    color = "#60A5FA",
                    count = 8,
                    total = 550,
                    percent = 11
                ),
                CategoryStat(
                    id = 3,
                    name = "Others",
                    icon = "category",
                    color = "#3B82F6",
                    count = 25,
                    total = 3950,
                    percent = 79
                )
            )
        )
    }
}

@Composable
fun SemiCirclePieChart(
    items: List<CategoryStat>,                         // ← доменная модель
    modifier: Modifier = Modifier
) {
    val textMeasurer = rememberTextMeasurer()

    // Считаем общую сумму для расчёта процентов
    val totalValue = items.sumOf { it.total.toDouble() }.toFloat()
    if (totalValue <= 0f) return

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- Сама диаграмма ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val strokeWidth = 6.dp.toPx()
                val radius = size.width / 2.5f
                val center = Offset(size.width / 2, size.height)

                val arcSize = Size(radius * 2, radius * 2)
                val topLeft = Offset(center.x - radius, center.y - radius)

                var startAngle = 180f

                items.forEachIndexed { index, item ->
                    // Высчитываем процент для этого сегмента
                    val percent = (item.total.toFloat() / totalValue) * 100f
                    val sweepAngle = (percent / 100f) * 180f

                    // Конвертируем HEX-строку в Color
                    val segmentColor = try {
                        Color(item.color.toColorInt())
                    } catch (_: Exception) {
                        Color.Gray    // fallback если HEX невалидный
                    }

                    // 1. Рисуем цветной сектор
                    drawArc(
                        color = segmentColor,
                        startAngle = startAngle,
                        sweepAngle = sweepAngle,
                        useCenter = true,
                        topLeft = topLeft,
                        size = arcSize
                    )

                    // 2. Белый разделитель (кроме последнего сегмента)
                    if (index < items.size - 1 && sweepAngle > 0) {
                        val endAngleRad = Math.toRadians((startAngle + sweepAngle).toDouble())
                        val endX = center.x + radius * cos(endAngleRad).toFloat()
                        val endY = center.y + radius * sin(endAngleRad).toFloat()

                        drawLine(
                            color = Color.White,
                            start = center,
                            end = Offset(endX, endY),
                            strokeWidth = strokeWidth
                        )
                    }

                    // 3. Текст процентов внутри сектора
                    if (item.total > 0) {
                        val midAngle = startAngle + sweepAngle / 2
                        val midAngleRad = Math.toRadians(midAngle.toDouble())

                        val textRadius = radius * 0.6f
                        val textX = center.x + textRadius * cos(midAngleRad).toFloat()
                        val textY = center.y + textRadius * sin(midAngleRad).toFloat()

                        val textLayout = textMeasurer.measure(
                            text = "${percent.toInt()}%",
                            style = TextStyle(
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )

                        drawText(
                            textLayoutResult = textLayout,
                            topLeft = Offset(
                                textX - textLayout.size.width / 2,
                                textY - textLayout.size.height / 2
                            )
                        )
                    }

                    startAngle += sweepAngle
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- Легенда снизу ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, item ->
                val legendColor = try {
                    Color(item.color.toColorInt())
                } catch (_: Exception) {
                    Color.Gray
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Цветной кружок
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(legendColor, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = item.name,    // ← name из CategoryStat
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = Color.DarkGray,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
                if (index < items.size - 1) {
                    Spacer(modifier = Modifier.width(24.dp))
                }
            }
        }
    }
}