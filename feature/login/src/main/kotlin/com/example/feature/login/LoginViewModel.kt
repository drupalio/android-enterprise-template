package com.example.feature.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.network.FakeApi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val fakeApi: FakeApi
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val success = fakeApi.login(username, password)
            _uiState.value = LoginUiState(
                isLoggedIn = success,
                isLoading = false,
                error = if (!success) "Invalid credentials" else null
            )
        }
    }

    data class LoginUiState(
        val isLoggedIn: Boolean = false,
        val isLoading: Boolean = false,
        val error: String? = null
    )
}
