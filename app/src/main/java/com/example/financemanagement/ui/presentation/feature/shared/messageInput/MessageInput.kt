package com.example.financemanagement.ui.presentation.feature.shared.messageInput

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.feature.shared.button.categories.CategoriesItem
import com.example.financemanagement.ui.presentation.feature.shared.text.TextField
import com.example.financemanagement.ui.theme.FinanceManagementTheme
import com.example.financemanagement.ui.theme.FinanceTheme

@Preview
@Composable
private fun PreviewMessageInput() {
    
    var messageSupport by remember { mutableStateOf("") }
    
    FinanceManagementTheme() {
        MessageInput(
            messageSupport = messageSupport,
            onCamera = {},
            onMicro = {},
            onSend = {},
            onMessageSupport = { messageSupport = it }
        )
    }
}

@Composable
fun MessageInput(
    modifier: Modifier = Modifier,
    messageSupport: String,
    onCamera: () -> Unit,
    onMicro: () -> Unit,
    onSend: () -> Unit,
    onMessageSupport: (String) -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = FinanceTheme.mainGreen,
                shape = RoundedCornerShape(15.dp)
            )
            .padding(
                top = 13.dp,
                end = 26.dp,
                bottom = 14.dp,
                start = 13.dp
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CategoriesItem(
            icon = R.drawable.ic_camera,
            sizeIcon = DpSize(14.dp,12.dp),
            shape = RoundedCornerShape(8.dp),
            tint = FinanceTheme.lettersAndIcons,
            backColor = FinanceTheme.lightGreen,
            onClick = onCamera,
            padding = PaddingValues(vertical = 7.dp, horizontal = 6.dp)
        )
        Spacer(modifier = Modifier.width(9.dp))
        TextField(
            basicModifier = Modifier.weight(1f),
            text = messageSupport,
            onTextChanged = onMessageSupport,
            paddingValues = PaddingValues(
                top = 9.dp,
                bottom = 6.dp,
                start = 14.dp
            ),
            placeholder = stringResource(R.string.write)
        )
        Spacer(modifier = Modifier.width(5.dp))
        CategoriesItem(
            icon = R.drawable.ic_micro,
            sizeIcon = DpSize(11.dp,15.dp),
            shape = RoundedCornerShape(8.dp),
            tint = FinanceTheme.lettersAndIcons,
            backColor = FinanceTheme.lightGreen,
            onClick = onMicro,
            padding = PaddingValues(
                top = 6.dp,
                end = 7.dp,
                bottom = 5.dp,
                start = 8.dp
            )
        )
        Spacer(modifier = Modifier.width(3.dp))
        CategoriesItem(
            icon = R.drawable.ic_send,
            sizeIcon = DpSize(14.dp,14.dp),
            shape = RoundedCornerShape(8.dp),
            tint = FinanceTheme.lettersAndIcons,
            backColor = FinanceTheme.lightGreen,
            onClick = onSend,
            padding = PaddingValues(
                top = 7.dp,
                end = 7.dp,
                bottom = 5.dp,
                start = 5.dp
            )
        )
    }
}