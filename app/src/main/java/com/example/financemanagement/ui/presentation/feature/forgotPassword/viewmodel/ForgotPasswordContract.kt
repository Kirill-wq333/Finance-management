package com.example.financemanagement.ui.presentation.feature.forgotPassword.viewmodel

import com.example.financemanagement.ui.core.viewmodel.ViewEffect
import com.example.financemanagement.ui.core.viewmodel.ViewEvent
import com.example.financemanagement.ui.core.viewmodel.ViewState

object ForgotPasswordContract {

    sealed interface State: ViewState{
        data object Content : State
    }

    sealed interface Event: ViewEvent{
        data class ForgotPassword(val email: String): Event
        data object OnGoogleSignInClick : Event
    }

    sealed interface Effect : ViewEffect {
        data class NavigateToNewPassword(val route: String) : Effect
        data class NavigateToSecurityPin(val route: String) : Effect
        data class ShowError(val message: String) : Effect
    }
}