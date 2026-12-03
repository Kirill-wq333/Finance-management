package com.example.financemanagement.ui.presentation.feature.shared.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuItemColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.feature.shared.picker.date.tools.PickerDateUtil
import com.example.financemanagement.ui.presentation.feature.shared.picker.date.tools.PickerDaysCalculator
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceManagementTheme
import com.example.financemanagement.ui.theme.FinanceTheme
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Preview
@Composable
private fun PreviewCalendarGrid() {
    FinanceManagementTheme() {

        var displayedMonth by remember { mutableLongStateOf(System.currentTimeMillis()) }
        var selectedDay by remember { mutableLongStateOf(System.currentTimeMillis()) }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.onBackground)
        ) {
            CalendarGrid(
                modifier = Modifier
                    .padding(horizontal = 40.dp, vertical = 100.dp),
                dateTimestamp = displayedMonth,
                selectedDayTimestamp = selectedDay,
                onChooseDay = { selectedDay = it },
                onMonthSelected = { monthIndex ->
                    displayedMonth = Calendar.getInstance().apply {
                        timeInMillis = displayedMonth
                        set(Calendar.MONTH, monthIndex)
                    }.timeInMillis
                },
                onYearSelected = { year ->
                    displayedMonth = Calendar.getInstance().apply {
                        timeInMillis = displayedMonth
                        set(Calendar.YEAR, year)
                    }.timeInMillis
                }
            )
        }
    }
}

@Composable
fun CalendarGrid(
    modifier: Modifier = Modifier,
    dateTimestamp: Long,
    selectedDayTimestamp: Long? = null,
    onChooseDay: (Long) -> Unit,
    maxSelectableTimestamp: Long = System.currentTimeMillis(),
    onMonthSelected: (Int) -> Unit,
    onYearSelected: (Int) -> Unit
) {
    val calendar = remember(dateTimestamp) {
        Calendar.getInstance().apply { timeInMillis = dateTimestamp }
    }
    val monthName = remember(dateTimestamp) {
        SimpleDateFormat("MMMM", Locale("ru"))
            .format(Date(dateTimestamp))
            .replaceFirstChar { it.uppercase() }
    }
    val year = calendar.get(Calendar.YEAR)

    val rawDaysList = remember(dateTimestamp) {
        PickerDaysCalculator(dateTimestamp).getDays()
    }

    val daysList = remember(rawDaysList, selectedDayTimestamp, dateTimestamp, maxSelectableTimestamp) {
        val displayedCal = Calendar.getInstance().apply { timeInMillis = dateTimestamp }
        val displayedYear = displayedCal.get(Calendar.YEAR)
        val displayedMonth = displayedCal.get(Calendar.MONTH)

        val selectedCal = selectedDayTimestamp?.let {
            Calendar.getInstance().apply { timeInMillis = it }
        }
        val isSameMonth = selectedCal?.let {
            it.get(Calendar.YEAR) == displayedYear && it.get(Calendar.MONTH) == displayedMonth
        } ?: false
        val selectedDayNum = selectedCal?.get(Calendar.DAY_OF_MONTH)

        val maxCal = Calendar.getInstance().apply { timeInMillis = maxSelectableTimestamp }
        val maxYear = maxCal.get(Calendar.YEAR)
        val maxMonth = maxCal.get(Calendar.MONTH)
        val maxDay = maxCal.get(Calendar.DAY_OF_MONTH)

        val isCurrentMonth = displayedYear == maxYear && displayedMonth == maxMonth
        val isFutureMonth = displayedYear > maxYear ||
                (displayedYear == maxYear && displayedMonth > maxMonth)

        rawDaysList.map { day ->
            val newSelected = isSameMonth && day.isActive && day.number == selectedDayNum
            val isClickable = day.isActive && !isFutureMonth &&
                    (!isCurrentMonth || day.number <= maxDay)
            day.copy(
                isSelected = newSelected,
                isActive = isClickable
            )
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth(),
    ) {
        MonthAndYearHeader(
            month = monthName,
            year = year,
            onMonthSelected = onMonthSelected,
            onYearSelected = onYearSelected
        )
        Spacer(modifier = Modifier.height(24.dp))
        WeakDaysRow()
        Spacer(modifier = Modifier.height(8.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            daysList.chunked(7).forEach { week ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    week.forEach { item ->
                        DayItem(
                            number = item.number,
                            isActive = item.isActive,
                            isSelected = item.isSelected,
                            onSelect = {
                                val selectedDayMillis =
                                    PickerDateUtil.setDay(dateTimestamp, item.number)
                                onChooseDay(selectedDayMillis)
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun WeakDaysRow(modifier: Modifier = Modifier) {
    val ruWeekdaysList = remember {
        listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")
    }
    Row(
        modifier = modifier.fillMaxWidth()
            .padding(horizontal = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(ruWeekdaysList.size) { i ->
            Text(
                text = ruWeekdaysList[i],
                style = MaterialTheme.typography.labelLarge,
                color = FinanceTheme.blueBtn,
            )
        }
    }
}

@Composable
fun MonthAndYearHeader(
    modifier: Modifier = Modifier,
    month: String,
    year: Int,
    onMonthSelected: (Int) -> Unit,
    onYearSelected: (Int) -> Unit
) {
    var monthDropdownExpanded by remember { mutableStateOf(false) }
    var yearDropdownExpanded by remember { mutableStateOf(false) }

    val monthNames = remember {
        SimpleDateFormat("MMMM", Locale("ru"))
            .let { fmt -> (0..11).map { fmt.format(Calendar.getInstance().apply { set(Calendar.MONTH, it) }.time).replaceFirstChar { c -> c.uppercase() } } }
    }
    val yearsList = remember {
        val now = Calendar.getInstance().get(Calendar.YEAR)
        (now - 5..now + 5).toList()
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Левая часть: ← Месяц ▼
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box {
                Row(
                    modifier = Modifier
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { monthDropdownExpanded = true }
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = month,
                        color = MaterialTheme.colorScheme.primary,
                        style = FinanceMTypography.bodySmall
                    )
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_arrow_bottom),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                }

                DropdownMenu(
                    containerColor = Color.White,
                    expanded = monthDropdownExpanded,
                    onDismissRequest = { monthDropdownExpanded = false }
                ) {
                    monthNames.forEachIndexed { index, name ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = name,
                                    style = FinanceMTypography.bodySmall
                                )
                            },
                            onClick = {
                                onMonthSelected(index)
                                monthDropdownExpanded = false
                            },
                        )
                    }
                }
            }
        }

        // Правая часть: Год ▼ →
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box {
                Row(
                    modifier = Modifier
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { yearDropdownExpanded = true }
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = year.toString(),
                        color = MaterialTheme.colorScheme.primary,
                        style = FinanceMTypography.bodySmall
                    )
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_arrow_bottom),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                }

                DropdownMenu(
                    containerColor = Color.White,
                    expanded = yearDropdownExpanded,
                    onDismissRequest = { yearDropdownExpanded = false }
                ) {
                    yearsList.forEach { y ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = y.toString(),
                                    style = FinanceMTypography.bodySmall
                                )
                            },
                            onClick = {
                                onYearSelected(y)
                                yearDropdownExpanded = false
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DayItem(
    modifier: Modifier = Modifier,
    number: Int,
    isActive: Boolean,
    isSelected: Boolean,
    onSelect: () -> Unit
) {

    val numberColor = if (isActive && isSelected) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.onPrimary
    val boxColor = if(isActive && isSelected) FinanceTheme.oceanBlueBtn else Color.Transparent

    Box(
        modifier = modifier
            .background(
                color = boxColor,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = { if (isActive) onSelect() }
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = number.toString(),
            color = numberColor,
            style = FinanceMTypography.labelLarge,
            modifier = Modifier
                .padding(
                    start = 5.86.dp,
                    top = 8.33.dp,
                    end = 5.36.dp,
                    bottom = 7.27.dp
                )
        )
    }
}