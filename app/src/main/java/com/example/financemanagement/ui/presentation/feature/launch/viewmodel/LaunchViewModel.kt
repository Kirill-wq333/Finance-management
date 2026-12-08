package com.example.financemanagement.ui.presentation.feature.launch.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.data.ui.storage.preferences.AppPreferencesImpl
import com.example.financemanagement.ui.core.viewmodel.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LaunchViewModel @Inject constructor(
    private val appPreferences: AppPreferencesImpl
) : BaseViewModel<LaunchScreenContract.Event, LaunchScreenContract.State, LaunchScreenContract.Effect>() {

    override fun setInitialState(): LaunchScreenContract.State = LaunchScreenContract.State.Content

    init {
        viewModelScope.launch {
            delay(1500)
            setState(LaunchScreenContract.State.Content)
        }
    }

    override fun handleEvent(event: LaunchScreenContract.Event) {
        when (event) {
            is LaunchScreenContract.Event.OnLoginSelected -> {
                viewModelScope.launch {
                    appPreferences.saveAuthDestination(AuthDestination.LOGIN)
                }
                setEffect { LaunchScreenContract.Effect.NavigateToOnboarding(event.route) }
            }
            is LaunchScreenContract.Event.OnRegisterSelected -> {
                viewModelScope.launch {
                    appPreferences.saveAuthDestination(AuthDestination.REGISTER)
                }
                setEffect { LaunchScreenContract.Effect.NavigateToOnboarding(event.route) }
            }
        }
    }
}
