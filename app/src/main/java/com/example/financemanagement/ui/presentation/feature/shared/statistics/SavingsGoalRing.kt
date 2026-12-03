package com.example.financemanagement.ui.presentation.feature.shared.statistics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.feature.shared.charts.BarGroup
import com.example.financemanagement.ui.presentation.feature.shared.charts.BarValue
import com.example.financemanagement.ui.presentation.feature.shared.charts.CategoryDonutChart
import com.example.financemanagement.ui.presentation.feature.shared.charts.CategorySlice
import com.example.financemanagement.ui.presentation.feature.shared.charts.WeeklyBarChart
import com.example.financemanagement.ui.theme.FinanceManagementTheme
import com.example.financemanagement.ui.theme.FinanceTheme

@Preview(showBackground = true, name = "Charts Dashboard", heightDp = 900)
@Composable
private fun ChartsDashboardPreview() {
    FinanceManagementTheme() {
        Surface(modifier = Modifier.padding(16.dp)) {
            Column(
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // === 1. Bar chart ===
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "April Expenses",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                // Иконка поиска
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(FinanceTheme.blueBtn, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(ImageVector.vectorResource(R.drawable.ic_category_navigation), null, tint = Color.White, modifier = Modifier.size(16.dp))
                                }
                                // Иконка календаря
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(FinanceTheme.blueBtn, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(ImageVector.vectorResource(R.drawable.ic_category_navigation), null, tint = Color.White, modifier = Modifier.size(16.dp))
                                }
                            }
                        }
                        Spacer(Modifier.height(16.dp))
                        WeeklyBarChart(
                            data = listOf(
                                BarGroup(
                                    "1st W",
                                    listOf(
                                        BarValue(2000f, Color(0xFF10B981)),
                                        BarValue(1000f, Color(0xFF3B82F6))
                                    )
                                ),
                                BarGroup("2nd W", listOf(BarValue(4000f, Color(0xFF10B981)), BarValue(1000f, Color(0xFF3B82F6)))),
                                BarGroup("3rd W", listOf(BarValue(7000f, Color(0xFF10B981)), BarValue(2000f, Color(0xFF3B82F6)))),
                                BarGroup("4th W", listOf(BarValue(5000f, Color(0xFF10B981)), BarValue(3000f, Color(0xFF3B82F6))))
                            )
                        )
                    }
                }

                // === 2. Donut chart ===
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Spending by Category", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(16.dp))
                        CategoryDonutChart(
                            slices = listOf(
                                CategorySlice("Groceries", 10f, Color(0xFF1E3A8A)),
                                CategorySlice("Food",      11f, Color(0xFF60A5FA)),
                                CategorySlice("Others",    79f, Color(0xFF3B82F6))
                            )
                        )
                    }
                }

                // === 3. Savings goals ===
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Savings On Goals", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(16.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            SavingsGoalRing(
                                title = "Travel",
                                percent = 30,
                                icon = ImageVector.vectorResource(R.drawable.ic_category_navigation),
                                bgColor = Color(0xFF60A5FA),
                                modifier = Modifier.size(100.dp)
                            )
                            SavingsGoalRing(
                                title = "Car",
                                percent = 50,
                                icon = ImageVector.vectorResource(R.drawable.ic_category_navigation),
                                bgColor = Color(0xFF3B82F6),
                                modifier = Modifier.size(100.dp)
                            )
                            SavingsGoalRing(
                                title = "Vacation",
                                percent = 17,
                                icon = ImageVector.vectorResource(R.drawable.ic_category_navigation),
                                bgColor = Color(0xFF1E3A8A),
                                modifier = Modifier.size(100.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SavingsGoalRing(
    title: String,
    percent: Int,                  // 0..100
    icon: ImageVector,
    modifier: Modifier = Modifier,
    ringColor: Color = Color.White,        // цвет заполненной дуги
    trackColor: Color = Color.White.copy(alpha = 0.3f),  // фон кольца
    bgColor: Color = Color(0xFF60A5FA),   // фон плитки
    iconColor: Color = Color.White
) {
    Box(
        modifier = modifier
            .size(120.dp)
            .background(bgColor, RoundedCornerShape(20.dp)),
        contentAlignment = Alignment.Center
    ) {
        // Кольцо рисуем через drawWithContent, чтобы поверх лежал контент
        Box(
            modifier = Modifier
                .size(80.dp)
                .drawWithContent {
                    drawContent()  // сначала рисуем контент (иконку/текст)
                    // затем кольцо поверх
                    val stroke = 8.dp.toPx()
                    val diameter = size.minDimension - stroke
                    val topLeft = Offset(
                        (size.width - diameter) / 2,
                        (size.height - diameter) / 2
                    )
                    // Track (фон)
                    drawArc(
                        color = trackColor,
                        startAngle = -90f,
                        sweepAngle = 360f,
                        useCenter = false,
                        topLeft = topLeft,
                        size = Size(diameter, diameter),
                        style = Stroke(width = stroke, cap = StrokeCap.Round)
                    )
                    // Progress
                    drawArc(
                        color = ringColor,
                        startAngle = -90f,
                        sweepAngle = 360f * (percent / 100f),
                        useCenter = false,
                        topLeft = topLeft,
                        size = Size(diameter, diameter),
                        style = Stroke(width = stroke, cap = StrokeCap.Round)
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            // В центре — иконка или процент
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconColor,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "$percent%",
                    color = Color.White,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        // Title снизу
        Text(
            text = title,
            color = Color.White,
            fontSize = 11.sp,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 8.dp)
        )
    }
}