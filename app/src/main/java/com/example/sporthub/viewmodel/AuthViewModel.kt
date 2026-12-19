
package com.example.sporthub.viewmodel

import android.os.Bundle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sporthub.domain.repository.AuthRepository
import com.example.sporthub.data.repository.FirestoreRepository
import com.google.firebase.analytics.FirebaseAnalytics
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null
)

class AuthViewModel(
    private val repository: AuthRepository,
    private val firestoreRepository: FirestoreRepository,
    private val analytics: FirebaseAnalytics
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    val isLoggedIn: Boolean
        get() = repository.currentUser() != null

    fun register(email: String, password: String, onSuccess: () -> Unit) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = AuthUiState(error = "Enter email and password")
            return
        }

        if (password.length < 6) {
            _uiState.value = AuthUiState(
                error = "Password must contain at least 6 characters"
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            val result = repository.register(email, password)

            result.onSuccess { user ->
                try {
                    firestoreRepository.saveUserData(
                        userId = user.uid,
                        name = user.email ?: email
                    )

                    analytics.logEvent(
                        "register_success",
                        Bundle().apply {
                            putString("method", "email")
                        }
                    )

                    _uiState.value = AuthUiState()
                    onSuccess()
                } catch (e: Exception) {
                    _uiState.value = AuthUiState(
                        error = e.localizedMessage ?: "Failed to save user data"
                    )
                }
            }.onFailure {
                _uiState.value = AuthUiState(
                    error = it.localizedMessage ?: "Registration failed"
                )
            }
        }
    }

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = AuthUiState(error = "Enter email and password")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            val result = repository.login(email, password)

            result.onSuccess {
                analytics.logEvent(
                    "login_success",
                    Bundle().apply {
                        putString("method", "email")
                    }
                )

                _uiState.value = AuthUiState()
                onSuccess()
            }.onFailure {
                _uiState.value = AuthUiState(
                    error = it.localizedMessage ?: "Login failed"
                )
            }
        }
    }

    fun logout() {
        repository.logout()
    }
}
