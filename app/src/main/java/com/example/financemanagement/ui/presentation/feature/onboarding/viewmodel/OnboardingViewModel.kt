package com.example.financemanagement.ui.presentation.feature.onboarding.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.data.ui.storage.preferences.AppPreferencesImpl
import com.example.financemanagement.ui.core.viewmodel.BaseViewModel
import com.example.financemanagement.ui.presentation.approutes.AppRoutes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val appPreferences: AppPreferencesImpl
) : BaseViewModel<OnboardingScreenContract.Event, OnboardingScreenContract.State, OnboardingScreenContract.Effect>() {

    override fun setInitialState(): OnboardingScreenContract.State =
        OnboardingScreenContract.State.Onboarding(currentPage = 0, totalPages = 2)

    override fun handleEvent(event: OnboardingScreenContract.Event) {
        when (event) {
            is OnboardingScreenContract.Event.OnPageChanged -> {
                setState(
                    OnboardingScreenContract.State.Onboarding(
                        currentPage = event.page,
                        totalPages = 2
                    )
                )

                if (event.page == 1) {
                    navigateToAuthScreen()
                }
            }
        }
    }

    private fun navigateToAuthScreen() {
        viewModelScope.launch(dispatcher) {

            delay(1500.milliseconds)

            val savedDestination = appPreferences.getAuthDestination()

            val route = when (savedDestination) {
                AppRoutes.REGISTER -> AppRoutes.REGISTER
                AppRoutes.LOGIN -> AppRoutes.LOGIN
                AppRoutes.FORGOT_PASSWORD -> AppRoutes.FORGOT_PASSWORD
                else -> AppRoutes.LOGIN
            }

            setEffect { OnboardingScreenContract.Effect.NavigateToAuthScreen(route) }
        }
    }
}