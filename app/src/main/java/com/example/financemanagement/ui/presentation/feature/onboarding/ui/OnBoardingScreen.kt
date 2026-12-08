package com.example.financemanagement.ui.presentation.feature.onboarding.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.financemanagement.R
import com.example.financemanagement.ui.presentation.approutes.AppRoutes
import com.example.financemanagement.ui.presentation.feature.onboarding.viewmodel.OnboardingScreenContract
import com.example.financemanagement.ui.presentation.feature.onboarding.viewmodel.OnboardingViewModel
import com.example.financemanagement.ui.presentation.feature.shared.cover.FinanceCover
import com.example.financemanagement.ui.theme.FinanceMTypography
import com.example.financemanagement.ui.theme.FinanceManagementTheme
import com.example.financemanagement.ui.theme.FinanceTheme


@Preview
@Composable
private fun PreviewOnBoardingScreen() {

    FinanceManagementTheme() {
        OnBoarding(
            onboarding = listOf(
                OnBoarding(R.drawable.illustration1, "Добро пожаловать"),
                OnBoarding(R.drawable.illustration2, "Готовы?")
            ),
            pagerState = rememberPagerState(initialPage = 0, pageCount = { 2 }),
            navController = rememberNavController()
        )
    }
}

@Composable
fun OnBoardingScreen(
    vm: OnboardingViewModel,
    navController: NavHostController
) {
    val onboarding = listOf(
        OnBoarding(
            icon = R.drawable.illustration1,
            headerText = "Добро пожаловать в «Менеджер расходов»"
        ),
        OnBoarding(
            icon = R.drawable.illustration2,
            headerText = "Готовы ли вы взять свои финансы под контроль?"
        )
    )

    val state by vm.state.collectAsState()
    val effect = vm.effect

    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { onboarding.size }
    )

    LaunchedEffect(Unit) {
        effect.collect { onboardingEffect ->
            when (onboardingEffect) {
                is OnboardingScreenContract.Effect.NavigateToAuthScreen -> {
                    navController.navigate(onboardingEffect.route) {
                        popUpTo(AppRoutes.ONBOARDING) { inclusive = true }
                    }
                }
            }
        }
    }

    LaunchedEffect(pagerState.currentPage) {
        vm.setEvent(OnboardingScreenContract.Event.OnPageChanged(pagerState.currentPage))
    }

    when (val currentState = state) {
        is OnboardingScreenContract.State.Onboarding -> {

            OnBoarding(
                onboarding = onboarding,
                pagerState = pagerState,
                navController = navController
            )
        }
    }
}

@Composable
fun OnBoarding(
    onboarding: List<OnBoarding>,
    pagerState: PagerState,
    navController: NavHostController
) {


    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxSize(),
        userScrollEnabled = true
    ) { page ->
        val currentItem = onboarding.getOrNull(page) ?: return@HorizontalPager

        FinanceCover(
            modifierHeader = Modifier
                .padding(top = 91.dp),
            textHeader = currentItem.headerText,
            navController = navController,
            visibleNotification = false,
            visibleBtnBack = false,
            styleText = FinanceMTypography.headlineSmall,
            content = {
                Content(
                    illustration = currentItem.icon,
                    activeCircle = pagerState.currentPage
                )
            }
        )
    }
}


@Composable
private fun Content(
    modifier: Modifier = Modifier,
    illustration: Int,
    activeCircle: Int
) {
    Column(
        modifier = Modifier
            .padding(
                top = 135.dp,
                start = 98.dp,
                bottom = 112.dp,
                end = 84.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(67.dp)
    ) {
        Box(
            modifier = Modifier.size(287.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(248.dp)
                    .background(
                        color = FinanceTheme.lightGreen,
                        shape = CircleShape
                    )
            )
            Image(
                painter = painterResource(illustration),
                contentDescription = null,
                modifier = Modifier.size(287.dp)
            )
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(27.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.next),
                color = MaterialTheme.colorScheme.outline,
                style = FinanceMTypography.headlineSmall,
                textAlign = TextAlign.Center
            )
            TwoCircle(activeCircle = activeCircle)
        }
    }
}

@Composable
fun TwoCircle(
    activeCircle: Int
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        repeat(2){ index ->
            val isActive = index == activeCircle

            Box(
                modifier = Modifier
                    .background(
                        color = if (isActive) MaterialTheme.colorScheme.primary else Color.Transparent,
                        shape = CircleShape
                    )
                    .border(
                        width = 2.dp,
                        color = if (isActive) Color.Transparent else MaterialTheme.colorScheme.secondaryContainer,
                        shape = CircleShape
                    )
                    .size(13.dp)
            )

        }
    }
}


data class OnBoarding(
    val icon: Int,
    val headerText: String
)
