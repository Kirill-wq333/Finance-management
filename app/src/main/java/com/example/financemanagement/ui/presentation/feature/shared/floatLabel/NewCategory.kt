package com.example.financemanagement.ui.presentation.feature.shared.floatLabel

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.feature.shared.button.Action
import com.example.financemanagement.ui.presentation.feature.shared.text.TextField
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceManagementTheme

@Preview
@Composable
private fun PreviewNewCategory() {
    var newCategory by remember { mutableStateOf("") }
    FinanceManagementTheme() {
        NewCategory(
            onCancel = {},
            onSaveCategory = {  },
            newCategory = newCategory,
            onNewCategoryChanged = { newCategory = it }
        )
    }
}

@Composable
fun NewCategory(
    modifier: Modifier = Modifier,
    onCancel: () -> Unit,
    onSaveCategory: () -> Unit,
    newCategory: String,
    onNewCategoryChanged: (String) -> Unit
) {
    Column(
         modifier = modifier
             .background(
                 color = MaterialTheme.colorScheme.background,
                 shape = RoundedCornerShape(20.dp)
             )
             .padding(
                 top = 72.dp,
                 end = 39.dp,
                 bottom = 69.dp,
                 start = 32.dp
             ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.new_category),
            color = MaterialTheme.colorScheme.tertiary,
            style = FinanceMTypography.titleSmall
        )
        Spacer(modifier = Modifier.height(14.dp))
        TextField(
            basicModifier = Modifier
                .fillMaxWidth(),
            text = newCategory,
            onTextChanged = onNewCategoryChanged,
            paddingValues = PaddingValues(
                top = 12.dp,
                bottom = 8.dp,
                start = 17.dp
            ),
            placeholder = stringResource(R.string.write)
        )
        Spacer(modifier = Modifier.height(18.dp))
        Action(
            btnModifier = Modifier.width(218.dp),
            onFirstClickBtn = onSaveCategory,
            onSecondClickBtn = onCancel,
            firstBtnText = R.string.btn_save
        )
    }
}