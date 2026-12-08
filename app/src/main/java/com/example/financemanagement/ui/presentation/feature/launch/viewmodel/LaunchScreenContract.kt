package com.example.financemanagement.ui.presentation.feature.launch.viewmodel

import com.example.financemanagement.ui.core.viewmodel.ViewEffect
import com.example.financemanagement.ui.core.viewmodel.ViewEvent
import com.example.financemanagement.ui.core.viewmodel.ViewState

object AuthDestination {
    const val LOGIN = "login"
    const val REGISTER = "register"
}

object LaunchScreenContract {

    sealed interface Event : ViewEvent {
        data class OnLoginSelected(val route: String) : Event
        data class OnRegisterSelected(val route: String) : Event
    }

    sealed interface State : ViewState {
        data object Content : State
    }

    sealed interface Effect : ViewEffect {
        data class NavigateToOnboarding(val route: String) : Effect
    }
}