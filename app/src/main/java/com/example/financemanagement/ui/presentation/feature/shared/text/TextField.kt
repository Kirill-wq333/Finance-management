package com.example.financemanagement.ui.presentation.feature.shared.text

import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.financemanagement.R
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceTheme

@Composable
fun PasswordTextField(
    modifier: Modifier = Modifier,
    passwordText: String,
    password: String,
    onPasswordChange: (String) -> Unit
) {
    TitleWithContent(
        modifier = modifier,
        title = passwordText,
        content = {
            TextField(
                text = password,
                onTextChanged = onPasswordChange,
                trailingIcon = R.drawable.ic_eye,
                visibleTrailingIcon = true,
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
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    minLines: Int = 1,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    interactionSource: MutableInteractionSource? = null,
    cursorBrush: Brush = SolidColor(Color.Black),
    trailingIcon: Int,
    enable: Boolean = true,
    readOnly: Boolean = false,
    visibleTrailingIcon: Boolean = false
) {

    BasicTextField(
        modifier = basicModifier,
        value = text,
        onValueChange = onTextChanged,
        enabled = enable,
        readOnly = readOnly,
        textStyle = FinanceMTypography.bodySmall,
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
                    color = FinanceTheme.lightGreen
                )
        ) {
            if (placeholder.isNotEmpty()) {
                innerTextField()
            } else {
                Text(
                    text = placeholder,
                    color = FinanceTheme.greenBar,
                    style = stylePlaceholder
                )
            }

            if (visibleTrailingIcon) {
                Icon(
                    imageVector = ImageVector.vectorResource(trailingIcon),
                    contentDescription = null
                )
            }
        }
    }

}