package com.example.financemanagement.ui.presentation.feature.shared.statistics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.ui.feature.analytics.model.CategoryStat
import com.example.domain.ui.feature.analytics.model.WeekItem
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.feature.shared.charts.Chart
import com.example.financemanagement.ui.presentation.feature.shared.charts.SemiCirclePieChart
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceManagementTheme
import com.example.financemanagement.ui.theme.FinanceTheme

@Preview(showBackground = true, name = "Charts Dashboard", heightDp = 900)
@Composable
private fun ChartsDashboardPreview() {
    FinanceManagementTheme() {
        Surface(modifier = Modifier.padding(16.dp)) {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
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
                        }
                        Spacer(Modifier.height(16.dp))
                        Chart(
                            nameChart = "April Expenses",
                            data = listOf(
                                WeekItem("1st W", income = 2000.0, expense = 1000.0, net = 1000.0),
                                WeekItem("2nd W", income = 4000.0, expense = 1000.0, net = 3000.0),
                                WeekItem("3rd W", income = 7000.0, expense = 2000.0, net = 5000.0),
                                WeekItem("4th W", income = 5000.0, expense = 3000.0, net = 2000.0)
                            ),
                            openSearchScreen = {},
                            openCalendarScreen = {}
                        )
                    }
                }

                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Spending by Category", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(16.dp))
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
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
                }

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
                            Goals(
                                title = "Travel",
                                percent = 100,
                                icon = R.drawable.ic_car,
                                modifier = Modifier,
                                visibleGoals = true
                            )
                            SmallGoals(
                                title = R.string.saving_on_goals,
                                percent = 100,
                                icon = R.drawable.ic_car,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Goals(
    title: String,
    percent: Int,
    icon: Int,
    modifier: Modifier = Modifier,
    visibleGoals: Boolean = true
) {
    Box(
        modifier = modifier
            .background(
                FinanceTheme.lightBlueBtn,
                RoundedCornerShape(50.dp)
            )

    ) {
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(
                    top = 20.dp,
                    end = 30.29.dp,
                    bottom = 39.29.dp,
                    start = 31.dp
                )
                .size(107.71.dp)
                .drawWithContent {
                    drawContent()
                    // затем кольцо поверх
                    val stroke = 3.53.dp.toPx()
                    val diameter = size.minDimension - stroke
                    val topLeft = Offset(
                        (size.width - diameter) / 2,
                        (size.height - diameter) / 2
                    )
                    drawArc(
                        color = FinanceTheme.backLightMode,
                        startAngle = -90f,
                        sweepAngle = 360f,
                        useCenter = false,
                        topLeft = topLeft,
                        size = Size(diameter, diameter),
                        style = Stroke(width = stroke, cap = StrokeCap.Round)
                    )
                    drawArc(
                        color = FinanceTheme.oceanBlueBtn,
                        startAngle = -90f,
                        sweepAngle = 360f * (percent / 100f),
                        useCenter = false,
                        topLeft = topLeft,
                        size = Size(diameter, diameter),
                        style = Stroke(width = stroke, cap = StrokeCap.Round)
                    )
                },
            contentAlignment = Alignment.Center
        ){}
        if (visibleGoals) {
            Icon(
                imageVector = ImageVector.vectorResource(icon),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.surfaceTint,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 65.dp)
            )
        } else {
            Text(
                text = "$percent%",
                color = MaterialTheme.colorScheme.surfaceTint,
                style = FinanceMTypography.titleMedium,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 70.dp)
            )
        }
        Text(
            text = title,
            color = MaterialTheme.colorScheme.surfaceTint,
            style = FinanceMTypography.bodySmall,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 22.dp)
        )

    }
}


@Composable
fun SmallGoals(
    modifier: Modifier = Modifier,
    title: Int,
    percent: Int,
    icon: Int
) {
    Box(
        modifier = modifier
            .background(Color.Unspecified)
            .size(71.dp,130.dp),
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .size(68.34.dp)
                .drawWithContent {
                    drawContent()
                    // затем кольцо поверх
                    val stroke = 2.32.dp.toPx()
                    val diameter = size.minDimension - stroke
                    val topLeft = Offset(
                        (size.width - diameter) / 2,
                        (size.height - diameter) / 2
                    )
                    drawArc(
                        color = FinanceTheme.backLightMode,
                        startAngle = -90f,
                        sweepAngle = 360f,
                        useCenter = false,
                        topLeft = topLeft,
                        size = Size(diameter, diameter),
                        style = Stroke(width = stroke, cap = StrokeCap.Round)
                    )
                    drawArc(
                        color = FinanceTheme.oceanBlueBtn,
                        startAngle = -90f,
                        sweepAngle = 360f * (percent / 100f),
                        useCenter = false,
                        topLeft = topLeft,
                        size = Size(diameter, diameter),
                        style = Stroke(width = stroke, cap = StrokeCap.Round)
                    )
                },
            contentAlignment = Alignment.Center
        ) {}
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(icon),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.surfaceTint,
                modifier = Modifier
                    .fillMaxWidth(0.5f)
                    .fillMaxHeight(0.5f)
                    .aspectRatio(1f)
            )

            Text(
                text = stringResource(title),
                color = MaterialTheme.colorScheme.surfaceTint,
                style = FinanceMTypography.labelSmall,
                textAlign = TextAlign.Center,
                modifier = Modifier
            )
        }

    }
}