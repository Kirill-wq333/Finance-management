package com.example.financemanagement.ui.presentation.feature.launch.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.approutes.AppRoutes
import com.example.financemanagement.ui.presentation.feature.launch.viewmodel.LaunchScreenContract
import com.example.financemanagement.ui.presentation.feature.launch.viewmodel.LaunchViewModel
import com.example.financemanagement.ui.presentation.feature.shared.appLogo.AppLogo
import com.example.financemanagement.ui.presentation.feature.shared.button.Action
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceTheme

@Composable
fun LaunchScreen(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    vm: LaunchViewModel
) {

    val state by vm.state.collectAsState()
    val effect = vm.effect

    LaunchedEffect(Unit) {
        effect.collect { launchEffect ->
            when (launchEffect) {
                is LaunchScreenContract.Effect.NavigateToOnboarding -> {
                    navController.navigate(launchEffect.route)
                }
            }
        }
    }

    when (val currentState = state) {
        is LaunchScreenContract.State.Content -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .background(
                        color = MaterialTheme.colorScheme.secondary
                    ),
                contentAlignment = Alignment.Center
            ) {
                Content(
                    onLogIn = {
                        vm.setEvent(
                            LaunchScreenContract.Event.OnLoginSelected(route = AppRoutes.ONBOARDING)
                        )
                    },
                    onSignUp = {
                        vm.setEvent(
                            LaunchScreenContract.Event.OnRegisterSelected(route = AppRoutes.ONBOARDING)
                        )
                    },
                    onForgotPassword = {
                        vm.setEvent(
                            LaunchScreenContract.Event.OnForgotPasswordSelected(route = AppRoutes.ONBOARDING)
                        )
                    }
                )
            }
        }
    }
}

@Composable
private fun Content(
    modifier: Modifier = Modifier,
    onLogIn: () -> Unit,
    onSignUp: () -> Unit,
    onForgotPassword: () -> Unit
) {
    Column(
        modifier = modifier
            .padding(horizontal = 100.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AppLogo(
            colorLogo = FinanceTheme.mainGreen,
            colorText = FinanceTheme.mainGreen
        )
        Spacer(modifier = Modifier.height(71.dp))
        Action(
            btnModifier = Modifier.width(200.dp),
            firstBtnText = R.string.btn_log_in,
            onFirstClickBtn = onLogIn,
            onSecondClickBtn = onSignUp,
            spacer = 12.dp,
            secondBtnText = R.string.btn_sign_up
        )
        Spacer(modifier = Modifier.height(1.dp))

        Text(
            text = stringResource(R.string.forgot_password_question),
            color = MaterialTheme.colorScheme.outline,
            style = FinanceMTypography.labelLarge,
            modifier = Modifier
                .clickable(
                    onClick = onForgotPassword,
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                )
        )
    }
}