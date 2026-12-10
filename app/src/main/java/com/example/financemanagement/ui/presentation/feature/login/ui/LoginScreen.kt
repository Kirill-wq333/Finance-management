package com.example.financemanagement.ui.presentation.feature.login.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.feature.forgotPassword.ui.DownContent
import com.example.financemanagement.ui.presentation.feature.shared.button.FinanceButton
import com.example.financemanagement.ui.presentation.feature.shared.cover.FinanceCover
import com.example.financemanagement.ui.presentation.feature.shared.text.CustomTextField
import com.example.financemanagement.ui.presentation.feature.shared.text.PasswordTextField
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceTheme

@Composable
fun LoginScreen(
    navController: NavHostController
) {
    Login(
        navController = navController
    )
}

@Composable
fun Login(
    navController: NavHostController
) {
    FinanceCover(
        modifierHeader = Modifier
            .padding(top = 68.dp, bottom = 65.dp),
        textHeader = stringResource(R.string.welcome),
        navController = navController,
        visibleNotification = false,
        visibleBtnBack = false,
        styleText = FinanceMTypography.headlineSmall,
        content = {
            Content(
                onSignUp = TODO(),
                openHomeScreen = TODO(),
                onSignUpClick = TODO(),
                onGoogleClick = TODO(),
                onFacebookClick = TODO()
            )
        }
    )
}

@Composable
private fun Content(
    onSignUp: () -> Unit,
    openHomeScreen: () -> Unit,
    onSignUpClick: () -> Unit,
    onGoogleClick: () -> Unit,
    onFacebookClick: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(
                top = 92.dp,
                end = 38.dp,
                bottom = 82.dp,
                start = 36.dp
            )
    ) {
        CustomTextField(
            text = email,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            placeholder = "example@example.com",
            title = stringResource(R.string.username_or_email),
            onTextChanged = { email = it }
        )
        PasswordTextField(
            password = password,
            onPasswordChange = { password = it },
            titlePassword = stringResource(R.string.password),
        )
        ActionLogin(
            onSignUp = onSignUp,
            openHomeScreen = openHomeScreen
        )
        DownContent(
            onGoogleClick = onGoogleClick,
            onFacebookClick = onFacebookClick,
            onSignUpClick = onSignUpClick
        )
    }
}

@Composable
private fun ActionLogin(
    modifier: Modifier = Modifier,
    onSignUp: () -> Unit,
    openHomeScreen: () -> Unit
) {


    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        FinanceButton(
            modifier = Modifier.width(200.dp),
            text = stringResource(R.string.btn_log_in),
            onClick = openHomeScreen,
            colorButton = FinanceTheme.mainGreen
        )
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = stringResource(R.string.forgot_password_question),
            color = MaterialTheme.colorScheme.outline,
            style = FinanceMTypography.labelLarge
        )
        Spacer(modifier = Modifier.height(24.dp))
        FinanceButton(
            modifier = Modifier.width(200.dp),
            text = stringResource(R.string.btn_sign_up),
            onClick = onSignUp,
            colorButton = FinanceTheme.lightGreen
        )
        Spacer(modifier = Modifier.height(23.dp))
        Text(
            text = ,
            color = MaterialTheme.colorScheme.outline,
            style = FinanceMTypography.labelLarge
        )
    }
}