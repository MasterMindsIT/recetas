package com.nutriweek.app.feature_auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nutriweek.app.feature_auth.data.AuthStubRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class RecoverUiState(
    val email: String = "",
    val emailError: String? = null,
    val isLoading: Boolean = false,
    val message: String? = null
)

class RecoverViewModel(
    private val repo: AuthStubRepository = AuthStubRepository()
) : ViewModel() {

    private val _ui = MutableStateFlow(RecoverUiState())
    val ui: StateFlow<RecoverUiState> = _ui

    // One-shot: tras enviar, volvemos a login
    val backToLogin = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    fun onEmailChange(v: String) {
        _ui.value = _ui.value.copy(email = v, emailError = null, message = null)
    }

    fun onRecover() {
        val s = _ui.value
        if (!repo.isValidEmail(s.email)) {
            _ui.value = s.copy(emailError = "Email inválido")
            return
        }

        _ui.value = s.copy(isLoading = true, message = null)
        viewModelScope.launch {
            val result = repo.recover(s.email)
            if (result.isSuccess) {
                _ui.value = _ui.value.copy(isLoading = false, message = "Instrucciones enviadas")
                backToLogin.emit(Unit)
            } else {
                _ui.value = _ui.value.copy(isLoading = false, message = result.exceptionOrNull()?.message)
            }
        }
    }
}


