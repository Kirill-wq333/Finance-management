package com.example.financemanagement.ui.presentation.feature.shared.text

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.example.domain.ui.feature.categories.model.Category
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.feature.shared.button.categories.CategoriesItem
import com.example.financemanagement.ui.presentation.feature.shared.calendar.CalendarGrid
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceManagementTheme
import com.example.financemanagement.ui.theme.FinanceTheme
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale


@Preview
@Composable
private fun PreviewTextFields() {
    var date by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var text by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    FinanceManagementTheme() {
        Column() {
            MessageTextField(
                message = message,
                onMessageChanged = { message = it }
            )
            DateTextField(
                titleDate = "Date",
                date = date,
                onDateChanged = { date = it },
                displayedMonthTimestamp = 21,
                selectedDayTimestamp = 321,
                onDisplayedMonthChanged = {},
                onDaySelected = {}
            )
            PasswordTextField(
                titlePassword = "Password",
                password = password,
                onPasswordChange = { password = it },
            )
            CustomTextField(
                title = "Email",
                text = text,
                placeholder = "example@example.com",
                onTextChanged = { text = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )
            CategoryTextField(
                titleCategory = "Category",
                category = "Food",
                onCategory = {},
                categories = listOf(
                    Category(
                        id = 1,
                        userId = 1,
                        name = "Food",
                        icon = "",
                        color = "",
                        type = "food",
                        isDefault = 21,
                        createdAt = ""
                    ),
                    Category(
                        id = 2,
                        userId = 1,
                        name = "Transport",
                        icon = "",
                        color = "",
                        type = "transport",
                        isDefault = 21,
                        createdAt = ""
                    ),
                    Category(
                        id = 3,
                        userId = 1,
                        name = "Groceries",
                        icon = "",
                        color = "",
                        type = "groceries",
                        isDefault = 21,
                        createdAt = ""
                    ),
                    Category(
                        id = 4,
                        userId = 1,
                        name = "Rent",
                        icon = "",
                        color = "",
                        type = "rent",
                        isDefault = 21,
                        createdAt = ""
                    ),
                    Category(
                        id = 5,
                        userId = 1,
                        name = "Gifts",
                        icon = "",
                        color = "",
                        type = "gifts",
                        isDefault = 21,
                        createdAt = ""
                    ),
                    Category(
                        id = 6,
                        userId = 1,
                        name = "Medicine",
                        icon = "",
                        color = "",
                        type = "medicine",
                        isDefault = 21,
                        createdAt = ""
                    ),
                )
            )
        }
    }
}

@Composable
fun MessageTextField(
    modifier: Modifier = Modifier,
    message: String,
    onMessageChanged: (String) -> Unit
) {
    TextField(
        text = message,
        onTextChanged = onMessageChanged,
        placeholder = "Введите сообщение",
        paddingValues = PaddingValues(8.dp),
        background = Color(0xFFDFF7E2),
        modifier = modifier
            .fillMaxWidth()
            .height(166.dp)
    )
}

@Composable
fun DateTextField(
    modifier: Modifier = Modifier,
    titleDate: String,
    date: String,
    onDateChanged: (String) -> Unit,
    displayedMonthTimestamp: Long,
    selectedDayTimestamp: Long,
    onDisplayedMonthChanged: (Long) -> Unit,
    onDaySelected: (Long) -> Unit,
) {
    val dateFormat = remember { SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()) }
    var visibleCalendarGrid by remember { mutableStateOf(false) }

    Column(
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        TitleWithContent(
            modifier = modifier.fillMaxWidth(),
            title = titleDate,
            content = {
                TextField(
                    modifier = Modifier.fillMaxWidth(),
                    text = date,
                    onTextChanged = onDateChanged,
                    visibleTrailingIcon = true,
                    singleLine = true,
                    maxLines = 1,
                    paddingValues = PaddingValues(
                        top = 10.dp,
                        end = 11.34.dp,
                        bottom = 9.dp,
                        start = 9.dp,
                    ),
                    trailingIcon = {
                        CategoriesItem(
                            icon = R.drawable.ic_calendar,
                            tint = FinanceTheme.lettersAndIcons,
                            padding = PaddingValues(
                                top = 4.98.dp,
                                start = 5.12.dp,
                                bottom = 5.4.dp,
                                end = 5.4.dp
                            ),
                            onClick = {
                                visibleCalendarGrid = !visibleCalendarGrid
                            },
                            sizeIcon = DpSize(13.15.dp, 11.62.dp),
                            shape = RoundedCornerShape(9.13.dp)
                        )
                    }
                )
            }
        )
        if (visibleCalendarGrid) {
            CalendarGrid(
                modifier = Modifier
                    .background(
                        color = MaterialTheme.colorScheme.onBackground,
                        shape = RoundedCornerShape(18.dp)
                    )
                    .padding(5.dp),
                dateTimestamp = displayedMonthTimestamp,
                selectedDayTimestamp = selectedDayTimestamp,
                onChooseDay = { clickedDay ->
                    onDaySelected(clickedDay)
                    onDateChanged(dateFormat.format(Date(clickedDay)))
                },
                onMonthSelected = { monthIndex ->
                    val cal = Calendar.getInstance().apply {
                        timeInMillis = displayedMonthTimestamp
                        set(Calendar.MONTH, monthIndex)
                    }
                    onDisplayedMonthChanged(cal.timeInMillis)
                },
                onYearSelected = { year ->
                    val cal = Calendar.getInstance().apply {
                        timeInMillis = displayedMonthTimestamp
                        set(Calendar.YEAR, year)
                    }
                    onDisplayedMonthChanged(cal.timeInMillis)
                }
            )
        }
    }
}

@Composable
fun PasswordTextField(
    modifier: Modifier = Modifier,
    titlePassword: String,
    password: String,
    onPasswordChange: (String) -> Unit,
    tintIcon: Color = Color.Unspecified
) {

    var isPasswordVisible by remember { mutableStateOf(false) }

    TitleWithContent(
        modifier = modifier,
        title = titlePassword,
        content = {
            TextField(
                modifier = Modifier.fillMaxWidth(),
                text = password,
                onTextChanged = onPasswordChange,
                visibleTrailingIcon = true,
                placeholder = "●●●●●●●●",
                singleLine = true,
                maxLines = 1,
                textStyle = FinanceMTypography.labelSmall,
                trailingIcon = {
                    Icon(
                        imageVector = ImageVector.vectorResource(
                            if (isPasswordVisible)R.drawable.ic_eye_on
                            else R.drawable.ic_eye
                        ),
                        contentDescription = null,
                        tint = tintIcon,
                        modifier = Modifier
                            .size(26.dp, 11.dp)
                            .clickable(
                                onClick = { isPasswordVisible = !isPasswordVisible },
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            )
                    )
                },
                paddingValues = PaddingValues(
                    top = 15.dp,
                    end = 15.86.dp,
                    bottom = 12.dp,
                    start = 36.dp,
                ),
                visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation('●'),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
            )
        }
    )
}

@Composable
fun CategoryTextField(
    modifier: Modifier = Modifier,
    titleCategory: String,
    category: String,
    onCategory: (Category) -> Unit,
    categories: List<Category>
) {
    var isExpanded by remember { mutableStateOf(false) }
    var placeholder by remember { mutableStateOf("Выберите категорию") }

    Column(
        modifier = Modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TitleWithContent(
            modifier = modifier
                .fillMaxWidth(),
            title = titleCategory,
            content = {
                Row(
                    modifier = Modifier
                        .clickable(
                            onClick = { isExpanded = !isExpanded },
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        )
                        .fillMaxWidth()
                        .background(
                            color = FinanceTheme.lightGreen,
                            shape = RoundedCornerShape(18.dp)
                        )
                        .padding(
                            top = 10.dp,
                            end = 19.dp,
                            bottom = 13.dp,
                            start = 9.dp,
                        ),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    if (category.isNotEmpty() && placeholder.isNotEmpty()) {
                        Text(
                            text = category,
                            color = FinanceTheme.lettersAndIcons,
                            style = FinanceMTypography.bodySmall
                        )
                    } else {
                        Text(
                            text = placeholder,
                            color = FinanceTheme.greenBar,
                            style = FinanceMTypography.bodySmall
                        )
                    }
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_arrow_bottom),
                        contentDescription = null,
                        tint = FinanceTheme.mainGreen,
                        modifier = Modifier.rotate(
                            if (isExpanded) 180f else 0f
                        )
                    )
                }
            }
        )
        if (isExpanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = FinanceTheme.lightGreen,
                        shape = RoundedCornerShape(18.dp)
                    )
                    .padding(
                        top = 8.dp,
                        start = 5.dp,
                        bottom = 8.dp
                    ),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                categories.forEach { category ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                onClick = {
                                    onCategory(category)
                                    isExpanded = false
                                },
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            ),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = category.name,
                            color = FinanceTheme.backDarkMode,
                            style = FinanceMTypography.bodySmall,
                            modifier = Modifier
                                .padding(vertical = 8.5.dp, horizontal = 16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CustomTextField(
    modifier: Modifier = Modifier,
    title: String,
    text: String,
    placeholder: String,
    onTextChanged: (String) -> Unit,
    keyboardOptions: KeyboardOptions
) {
    TitleWithContent(
        modifier = modifier,
        title = title,
        content = {
            TextField(
                modifier = Modifier
                    .fillMaxWidth(),
                text = text,
                onTextChanged = onTextChanged,
                placeholder = placeholder,
                singleLine = true,
                maxLines = 1,
                paddingValues = PaddingValues(
                    top = 10.dp,
                    end = 29.dp,
                    bottom = 11.dp,
                    start = 35.dp,
                ),
                keyboardOptions = keyboardOptions,
            )
        }
    )
}

@Composable
fun TitleWithContent(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
    title: String,
    spacer: Dp = 6.dp
) {
    Column(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(spacer),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = title,
            color = MaterialTheme.colorScheme.outline,
            style = FinanceMTypography.bodySmall,
            modifier = Modifier.padding(start = 18.dp)
        )
        content()
    }
}

@Composable
fun TextField(
    basicModifier: Modifier = Modifier,
    modifier: Modifier = Modifier,
    text: String,
    placeholder: String = "",
    stylePlaceholder: TextStyle = FinanceMTypography.labelSmall,
    onTextChanged: (String) -> Unit,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = false,
    background: Color = FinanceTheme.lightGreen,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    minLines: Int = 1,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    interactionSource: MutableInteractionSource? = null,
    cursorBrush: Brush = SolidColor(Color.Black),
    enable: Boolean = true,
    textStyle: TextStyle = FinanceMTypography.bodySmall,
    readOnly: Boolean = false,
    paddingValues: PaddingValues,
    trailingIcon: @Composable () -> Unit = {},
    visibleTrailingIcon: Boolean = false
) {

    BasicTextField(
        modifier = basicModifier,
        value = text,
        onValueChange = onTextChanged,
        enabled = enable,
        readOnly = readOnly,
        textStyle = textStyle,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        singleLine = singleLine,
        maxLines = maxLines,
        minLines = minLines,
        visualTransformation = visualTransformation,
        interactionSource = interactionSource,
        cursorBrush = cursorBrush,
    ){ innerTextField ->
        Row(
            modifier = modifier
                .background(
                    color = background,
                    shape = RoundedCornerShape(18.dp)
                )
                .padding(paddingValues),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (text.isNotEmpty() && placeholder.isNotEmpty()) {
                innerTextField()
            } else {
                Text(
                    text = placeholder,
                    color = FinanceTheme.greenBar,
                    style = stylePlaceholder
                )
            }

            if (visibleTrailingIcon) {
                trailingIcon()
            }
        }
    }

}