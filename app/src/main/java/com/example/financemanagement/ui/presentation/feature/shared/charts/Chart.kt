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
import com.example.data.ui.feature.goals.dto.GoalsDto
import com.example.financemanagement.ui.theme.montserrat
import kotlin.math.cos
import kotlin.math.sin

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
        SemiCirclePieChart(segments = chartData)
    }
}

@Composable
fun SemiCirclePieChart(
    segments: List<PieSegment>,
    modifier: Modifier = Modifier
) {
    val textMeasurer = rememberTextMeasurer()
    val totalValue = segments.sumOf { it.value.toDouble() }.toFloat()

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
                val strokeWidth = 6.dp.toPx() // Толщина белых разделителей
                val radius = size.width / 2.5f
                val center = Offset(size.width / 2, size.height)

                // Ограничиваем размер квадрата для отрисовки
                val arcSize = Size(radius * 2, radius * 2)
                val topLeft = Offset(center.x - radius, center.y - radius)

                var startAngle = 180f // Начинаем с левого края (180 градусов)

                segments.forEachIndexed { index, segment ->
                    val sweepAngle = (segment.value / totalValue) * 180f

                    // 1. Рисуем цветной сектор
                    drawArc(
                        color = segment.color,
                        startAngle = startAngle,
                        sweepAngle = sweepAngle,
                        useCenter = true,
                        topLeft = topLeft,
                        size = arcSize
                    )

                    // 2. Рисуем белый разделитель (поверх сектора)
                    // Добавляем проверку: рисуем линию только если это НЕ последний сектор
                    if (index < segments.size - 1 && sweepAngle > 0) {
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

                    // 3. Рисуем текст (проценты) внутри сектора
                    if (segment.value > 0) {
                        val midAngle = startAngle + sweepAngle / 2
                        val midAngleRad = Math.toRadians(midAngle.toDouble())

                        val textRadius = radius * 0.6f
                        val textX = center.x + textRadius * cos(midAngleRad).toFloat()
                        val textY = center.y + textRadius * sin(midAngleRad).toFloat()

                        val textLayout = textMeasurer.measure(
                            text = "${segment.value.toInt()}%",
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
            segments.forEachIndexed { index, segment ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Цветной кружок
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(segment.color, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = segment.label,
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = Color.DarkGray,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
                // Отступ между элементами легенды
                if (index < segments.size - 1) {
                    Spacer(modifier = Modifier.width(24.dp))
                }
            }
        }
    }
}