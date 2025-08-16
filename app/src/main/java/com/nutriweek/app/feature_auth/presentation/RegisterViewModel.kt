package com.nutriweek.app.feature_auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nutriweek.app.feature_auth.data.AuthStubRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirm: String = "",
    val nameError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmError: String? = null,
    val isLoading: Boolean = false,
    val message: String? = null
)

class RegisterViewModel(
    private val repo: AuthStubRepository = AuthStubRepository()
) : ViewModel() {

    private val _ui = MutableStateFlow(RegisterUiState())
    val ui: StateFlow<RegisterUiState> = _ui

    // One-shot: tras registro correcto volvemos a login
    val backToLogin = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    fun onNameChange(v: String) { _ui.value = _ui.value.copy(name = v, nameError = null, message = null) }
    fun onEmailChange(v: String) { _ui.value = _ui.value.copy(email = v, emailError = null, message = null) }
    fun onPasswordChange(v: String) { _ui.value = _ui.value.copy(password = v, passwordError = null, message = null) }
    fun onConfirmChange(v: String) { _ui.value = _ui.value.copy(confirm = v, confirmError = null, message = null) }

    fun onRegister() {
        val s = _ui.value
        var nameErr: String? = null
        var emailErr: String? = null
        var passErr: String? = null
        var confErr: String? = null

        if (s.name.isBlank()) nameErr = "Nombre requerido"
        if (!repo.isValidEmail(s.email)) emailErr = "Email inválido"
        if (s.password.length < 6) passErr = "Contraseña mínima 6 caracteres"
        if (s.confirm != s.password) confErr = "Las contraseñas no coinciden"

        if (nameErr != null || emailErr != null || passErr != null || confErr != null) {
            _ui.value = s.copy(
                nameError = nameErr, emailError = emailErr,
                passwordError = passErr, confirmError = confErr
            )
            return
        }

        _ui.value = s.copy(isLoading = true, message = null)
        viewModelScope.launch {
            val result = repo.register(s.name, s.email, s.password)
            if (result.isSuccess) {
                _ui.value = _ui.value.copy(isLoading = false)
                backToLogin.emit(Unit)
            } else {
                _ui.value = _ui.value.copy(isLoading = false, message = result.exceptionOrNull()?.message)
            }
        }
    }
}


