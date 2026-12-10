package com.example.financemanagement.ui.presentation.feature.login.viewmodel

import com.example.financemanagement.ui.core.viewmodel.ViewEffect
import com.example.financemanagement.ui.core.viewmodel.ViewEvent
import com.example.financemanagement.ui.core.viewmodel.ViewState

object LoginScreenContract {
    sealed interface State: ViewState{
        data object Content : State
    }

    sealed interface Effect: ViewEffect{
        data class NavigateToHome(val route: String): Effect
        data class ShowError(val message: String) : Effect
    }

    sealed interface Event: ViewEvent{
        data class Login(val email: String, val password: String): Event
        data object OnGoogleSignInClick : Event
    }
}