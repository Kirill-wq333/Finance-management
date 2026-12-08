package com.example.financemanagement.ui.presentation.feature.onboarding.viewmodel

import com.example.financemanagement.ui.core.viewmodel.ViewEffect
import com.example.financemanagement.ui.core.viewmodel.ViewEvent
import com.example.financemanagement.ui.core.viewmodel.ViewState

object OnboardingScreenContract {

    sealed interface Event : ViewEvent {
        data class OnPageChanged(val page: Int) : Event
    }

    sealed interface State : ViewState {
        data class Onboarding(
            val currentPage: Int = 0,
            val totalPages: Int = 2
        ) : State
    }

    sealed interface Effect : ViewEffect {
        data class NavigateToAuthScreen(val route: String) : Effect
    }
}