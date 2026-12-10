package com.example.financemanagement.ui.presentation.feature.forgotPassword.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.data.ui.storage.manage.AuthManager
import com.example.data.ui.storage.preferences.AppPreferencesImpl
import com.example.data.ui.storage.tokenprovider.TokenProvider
import com.example.domain.ui.feature.auth.interactor.AuthInteractor
import com.example.financemanagement.ui.core.viewmodel.BaseViewModel
import com.example.financemanagement.ui.presentation.approutes.AppRoutes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ForgotPasswordViewModel @Inject constructor(
    private val authInteractor: AuthInteractor,
    private val authManager: AuthManager,
    private val appPreferences: AppPreferencesImpl,
    private val tokenProvider: TokenProvider
): BaseViewModel<ForgotPasswordContract.Event, ForgotPasswordContract.State, ForgotPasswordContract.Effect>() {

    private val webClientId = "440921444294-oq26derk1hg06j15bkokq3k56sn7c6qh.apps.googleusercontent.com"

    override fun setInitialState(): ForgotPasswordContract.State = ForgotPasswordContract.State.Content

    override fun handleEvent(event: ForgotPasswordContract.Event) {
        when(event){
            is ForgotPasswordContract.Event.ForgotPassword -> forgotPassword(event.email)
            is ForgotPasswordContract.Event.OnGoogleSignInClick -> loginWithGoogle()
        }
    }

    private fun forgotPassword(email: String) {
        if (email.isBlank()) {
            setEffect { ForgotPasswordContract.Effect.ShowError("Введите email") }
            return
        }
        viewModelScope.launch(dispatcher) {
            authInteractor.forgotPassword(email).fold(
                onSuccess = {
                    setEffect { ForgotPasswordContract.Effect.NavigateToNewPassword(AppRoutes.NEW_PASSWORD) }
                },
                onFailure = { error ->
                    setEffect {
                        ForgotPasswordContract.Effect.ShowError(
                            error.message ?: "Не удалось отправить письмо"
                        )
                    }
                }
            )
        }
    }

    private fun loginWithGoogle() = viewModelScope.launch {
        updateState { ForgotPasswordContract.State.Content }

        authManager.signInWithGoogle(webClientId)
            .onSuccess { socialResult ->
                // Отправляем данные на твой бекенд
                authInteractor.social(
                    provider = socialResult.provider,
                    providerId = socialResult.providerId,
                    name = socialResult.name,
                    email = socialResult.email
                ).onSuccess { userSocial ->
                    // Сохраняем токен
                    val token = tokenProvider.getToken()
                    appPreferences.setUserToken(token)
                    setEffect { ForgotPasswordContract.Effect.NavigateToSecurityPin(AppRoutes.SECURITY_PIN) }
                }.onFailure { e ->
                    updateState { ForgotPasswordContract.State.Content }
                }
            }
            .onFailure { e ->
                updateState { ForgotPasswordContract.State.Content }
            }
    }
}