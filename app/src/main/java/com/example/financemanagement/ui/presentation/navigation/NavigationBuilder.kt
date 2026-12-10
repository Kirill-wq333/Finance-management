package com.example.financemanagement.ui.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.financemanagement.ui.presentation.approutes.AppRoutes
import com.example.financemanagement.ui.presentation.feature.forgotPassword.ui.ForgotPasswordScreen
import com.example.financemanagement.ui.presentation.feature.forgotPassword.viewmodel.ForgotPasswordViewModel
import com.example.financemanagement.ui.presentation.feature.launch.ui.LaunchScreen
import com.example.financemanagement.ui.presentation.feature.launch.viewmodel.LaunchViewModel
import com.example.financemanagement.ui.presentation.feature.onboarding.ui.OnBoardingScreen
import com.example.financemanagement.ui.presentation.feature.onboarding.viewmodel.OnboardingViewModel

@Composable
fun NavigationBuilder(
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = AppRoutes.LAUNCH
    ){
        composable(AppRoutes.LAUNCH){
            val vmLaunch = hiltViewModel<LaunchViewModel>()
            LaunchScreen(
                vm = vmLaunch,
                navController = navController
            )
        }
        composable(AppRoutes.LOGIN){

        }
        composable(AppRoutes.REGISTER){

        }
        composable(AppRoutes.ANALYSIS){

        }
        composable(AppRoutes.HOME){

        }
        composable(AppRoutes.ACCOUNT_BALANCE){

        }
        composable(AppRoutes.CATEGORIES){

        }
        composable(AppRoutes.NOTIFICATION){

        }
        composable(AppRoutes.ONBOARDING){
            val vmOnBoarding = hiltViewModel<OnboardingViewModel>()
            OnBoardingScreen(
                vm = vmOnBoarding,
                navController = navController
            )
        }
        composable(AppRoutes.PROFILE){

        }
        composable(AppRoutes.QUICKLY_ANALYSIS){

        }
        composable(AppRoutes.TRANSACTION){

        }
        composable(AppRoutes.TRANSACTIONS){

        }

        composable(AppRoutes.NEW_PASSWORD){

        }
        composable(AppRoutes.FORGOT_PASSWORD){
            val vmForgotPassword = hiltViewModel<ForgotPasswordViewModel>()

            ForgotPasswordScreen(
                vm = vmForgotPassword,
                navController = navController,
                navigateToSecurityPin = { navController.navigate(AppRoutes.SECURITY_PIN) },
                openSignUpScreen = { navController.navigate(AppRoutes.REGISTER) },
                navigateToNewPassword = { navController.navigate(AppRoutes.NEW_PASSWORD) }
            )
        }
        composable(AppRoutes.SECURITY_FINGERPRINT){

        }
        composable(AppRoutes.SECURITY_PIN){

        }
    }
}