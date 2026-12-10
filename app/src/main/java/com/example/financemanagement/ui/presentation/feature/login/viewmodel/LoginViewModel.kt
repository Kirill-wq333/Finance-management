package com.example.financemanagement.ui.presentation.feature.login.viewmodel

import com.example.financemanagement.ui.core.viewmodel.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(

): BaseViewModel<LoginScreenContract.Event, LoginScreenContract.State, LoginScreenContract.Effect>() {

    override fun setInitialState(): LoginScreenContract.State = LoginScreenContract.State.Content

    override fun handleEvent(event: LoginScreenContract.Event) {
        when(event){
            is LoginScreenContract.Event.Login -> {}
            is LoginScreenContract.Event.OnGoogleSignInClick -> {}
        }
    }
}