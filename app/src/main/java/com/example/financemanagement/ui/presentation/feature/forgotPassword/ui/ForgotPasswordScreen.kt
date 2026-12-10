package com.example.financemanagement.ui.presentation.feature.forgotPassword.ui

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.feature.forgotPassword.viewmodel.ForgotPasswordContract
import com.example.financemanagement.ui.presentation.feature.forgotPassword.viewmodel.ForgotPasswordViewModel
import com.example.financemanagement.ui.presentation.feature.shared.button.FinanceButton
import com.example.financemanagement.ui.presentation.feature.shared.cover.FinanceCover
import com.example.financemanagement.ui.presentation.feature.shared.text.CustomTextField
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceTheme

private interface ForgotPasswordCallback {
    fun openNewPasswordScreen(email: String) {}
    fun openSignUpScreen() {}
    fun onGoogle() {}
    fun onFacebook() {}
}
@Composable
fun ForgotPasswordScreen(
    vm: ForgotPasswordViewModel,
    navController: NavHostController,
    openSignUpScreen: () -> Unit,
    navigateToNewPassword: (String) -> Unit,
    navigateToSecurityPin: (String) -> Unit
) {
    val context = LocalContext.current
    val state by vm.state.collectAsState()
    val effect = vm.effect

    LaunchedEffect(Unit) {
        effect.collect { effect ->
            when (effect){
                is ForgotPasswordContract.Effect.NavigateToNewPassword -> navigateToNewPassword(effect.route)
                is ForgotPasswordContract.Effect.NavigateToSecurityPin -> navigateToSecurityPin(effect.route)
                is ForgotPasswordContract.Effect.ShowError -> Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
            }
        }

    }

    val callBack = object: ForgotPasswordCallback {
        override fun openNewPasswordScreen(email: String) = vm.handleEvent(ForgotPasswordContract.Event.ForgotPassword(email))
        override fun openSignUpScreen() = openSignUpScreen()
        override fun onFacebook() {}
        override fun onGoogle() = vm.handleEvent(ForgotPasswordContract.Event.OnGoogleSignInClick)
    }

    ForgotPassword(
        state = state,
        navController = navController,
        callback = callBack
    )
}

@Composable
private fun ForgotPassword(
    state: ForgotPasswordContract.State,
    navController: NavHostController,
    callback: ForgotPasswordCallback
) {
    when (val currentState = state) {
        is ForgotPasswordContract.State.Content -> {
            FinanceCover(
                modifierHeader = Modifier
                    .padding(top = 68.dp, bottom = 65.dp),
                textHeader = stringResource(R.string.forgot_password),
                navController = navController,
                visibleNotification = false,
                visibleBtnBack = false,
                styleText = FinanceMTypography.headlineSmall,
                content = {
                    Content(
                        onNextStepClick = { callback.openNewPasswordScreen(it) },
                        onSignUpClick = { callback.openSignUpScreen() },
                        onGoogleClick = { callback.onGoogle() },
                        onFacebookClick = { callback.onFacebook() }
                    )
                }
            )
        }
    }
}

@Composable
private fun Content(
    onNextStepClick: (String) -> Unit,
    onSignUpClick: () -> Unit,
    onGoogleClick: () -> Unit,
    onFacebookClick: () -> Unit
) {
    var email by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(
                top = 89.dp,
                end = 37.dp,
                bottom = 82.dp,
                start = 31.dp
            ),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = stringResource(R.string.reset_password),
                color = MaterialTheme.colorScheme.surface,
                style = FinanceMTypography.titleMedium
            )
            Spacer(modifier = Modifier.height(67.dp))
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
            CustomTextField(
                text = email,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                placeholder = "example@example.com",
                title = stringResource(R.string.enter_email_address),
                onTextChanged = { email = it }
            )
            Spacer(modifier = Modifier.height(45.dp))
            FinanceButton(
                modifier = Modifier.width(200.dp),
                text = stringResource(R.string.btn_next_step),
                colorButton = FinanceTheme.mainGreen,
                onClick = { onNextStepClick(email) }
            )
            }
            Spacer(modifier = Modifier.height(120.dp))
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                FinanceButton(
                    modifier = Modifier.width(260.dp),
                    text = stringResource(R.string.btn_sign_up),
                    colorButton = FinanceTheme.lightGreen,
                    onClick = onSignUpClick
                )
                Spacer(modifier = Modifier.height(18.dp))
                DownContent(
                    onSignUpClick =onSignUpClick,
                    onGoogleClick = onGoogleClick,
                    onFacebookClick = onFacebookClick
                )
            }
        }
    }
}

@Composable
fun DownContent(
    modifier: Modifier = Modifier,
    onGoogleClick: () -> Unit,
    onSignUpClick: () -> Unit,
    onFacebookClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.or_sign_up_with),
            color = MaterialTheme.colorScheme.secondaryContainer,
            style = FinanceMTypography.labelMedium
        )
        Spacer(modifier = Modifier.height(18.dp))
        GoogleAndFacebook(
            onGoogleClick = onGoogleClick,
            onFacebookClick = onFacebookClick
        )
        Spacer(modifier = Modifier.height(20.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ){
            Text(
                text = stringResource(R.string.dont_have_an_account),
                color = MaterialTheme.colorScheme.outline,
                style = FinanceMTypography.labelMedium
            )
            Text(
                text = stringResource(R.string.btn_sign_up),
                color = MaterialTheme.colorScheme.inverseSurface,
                style = FinanceMTypography.labelMedium,
                modifier = Modifier.clickable(
                    onClick = onSignUpClick
                )
            )
        }
    }
}

@Composable
fun GoogleAndFacebook(
    onGoogleClick: () -> Unit,
    onFacebookClick: () -> Unit
 ) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(17.dp)
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.ic_facebook),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondaryContainer,
            modifier = Modifier
                .clickable(
                    onClick = onFacebookClick,
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                )
                .size(32.71.dp, 32.65.dp)
        )
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.ic_google),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondaryContainer,
            modifier = Modifier
                .clickable(
                    onClick = onGoogleClick,
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                )
                .size(32.71.dp, 32.65.dp)
        )
    }
}