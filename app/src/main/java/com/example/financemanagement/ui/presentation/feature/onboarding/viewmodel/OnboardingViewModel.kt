package com.example.financemanagement.ui.presentation.feature.onboarding.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.data.ui.storage.preferences.AppPreferencesImpl
import com.example.financemanagement.ui.core.viewmodel.BaseViewModel
import com.example.financemanagement.ui.presentation.approutes.AppRoutes
import com.example.financemanagement.ui.presentation.feature.launch.viewmodel.AuthDestination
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
        viewModelScope.launch {

            delay(6000.milliseconds)

            val savedDestination = appPreferences.getAuthDestination()

            val route = when (savedDestination) {
                AuthDestination.REGISTER -> AppRoutes.REGISTER
                AuthDestination.LOGIN -> AppRoutes.LOGIN
                else -> AppRoutes.LOGIN
            }

            setEffect { OnboardingScreenContract.Effect.NavigateToAuthScreen(route) }
        }
    }
}