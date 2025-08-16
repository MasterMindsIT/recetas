package com.nutriweek.app.feature_auth.presentation


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nutriweek.app.feature_auth.data.AuthStubRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val isLoading: Boolean = false,
    val message: String? = null
)

class LoginViewModel(
    private val repo: AuthStubRepository = AuthStubRepository()
) : ViewModel() {

    private val _ui = MutableStateFlow(LoginUiState())
    val ui: StateFlow<LoginUiState> = _ui

    // Evento one-shot para navegar al menú cuando el login es correcto
    val navigateToMenu = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    fun onEmailChange(value: String) {
        _ui.value = _ui.value.copy(email = value, emailError = null, message = null)
    }

    fun onPasswordChange(value: String) {
        _ui.value = _ui.value.copy(password = value, passwordError = null, message = null)
    }

    fun onLogin() {
        val s = _ui.value
        var emailErr: String? = null
        var passErr: String? = null
        if (!repo.isValidEmail(s.email)) emailErr = "Formato de email inválido"
        if (s.password.length < 6) passErr = "Mínimo 6 caracteres"

        if (emailErr != null || passErr != null) {
            _ui.value = s.copy(emailError = emailErr, passwordError = passErr)
            return
        }

        _ui.value = s.copy(isLoading = true, message = null)
        viewModelScope.launch {
            val result = repo.login(s.email, s.password)
            if (result.isSuccess) {
                _ui.value = _ui.value.copy(isLoading = false)
                navigateToMenu.emit(Unit)
            } else {
                _ui.value = _ui.value.copy(isLoading = false, message = result.exceptionOrNull()?.message)
            }
        }
    }
}
