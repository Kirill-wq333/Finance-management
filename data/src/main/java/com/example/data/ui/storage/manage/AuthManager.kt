package com.example.data.ui.storage.manage

import android.content.Context
import android.os.Bundle
import androidx.credentials.Credential
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

data class SocialAuthResult(
    val provider: String,
    val providerId: String,
    val name: String,
    val email: String,
    val idToken: String
)

@Singleton
class AuthManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val firebaseAuth: FirebaseAuth
) {
    private val credentialManager = CredentialManager.create(context)

    /**
     * Вход через Google используя Credential Manager.
     */
    suspend fun signInWithGoogle(webClientId: String): Result<SocialAuthResult> = runCatching {
        // Используем стандартный GetCredentialRequest
        val request = GetCredentialRequest.Builder()
            .build()

        val response = credentialManager.getCredential(context, request)

        // Парсим ответ
        val idToken = extractGoogleIdToken(response.credential)
            ?: throw Exception("Не удалось получить Google ID Token")

        // Авторизуемся в Firebase с полученным токеном
        val firebaseCredential = GoogleAuthProvider.getCredential(idToken, null)
        val authResult = firebaseAuth.signInWithCredential(firebaseCredential).await()
        val user = authResult.user ?: throw Exception("Firebase вернул пустого пользователя")

        SocialAuthResult(
            provider = "google",
            providerId = user.uid,
            name = user.displayName ?: "Google User",
            email = user.email ?: "",
            idToken = idToken
        )
    }

    /**
     * Извлекаем idToken из ответа Credential Manager.
     * Так как пакет google.* может отсутствовать, парсим Bundle вручную.
     */
    private fun extractGoogleIdToken(credential: Credential): String? {
        // Проверяем, является ли ответ кастомным кредом (Google ID Token)
        if (credential is CustomCredential && credential.type == "androidx.credentials.googleid.idtoken") {
            val data: Bundle = credential.data
            // Извлекаем ID Token из Bundle по ключу
            return data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN")
        }
        return null
    }
}