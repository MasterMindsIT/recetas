package com.nutriweek.app.feature_auth.iu

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nutriweek.app.feature_auth.presentation.LoginViewModel
import com.nutriweek.app.R
import com.nutriweek.app.core.iu.PrimaryButton
import com.nutriweek.app.core.iu.StandardTextField
import com.nutriweek.app.core.iu.TertiaryButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onNavigateToRegister: () -> Unit,
    onNavigateToRecover: () -> Unit,
    onLoginSuccess: () -> Unit,
    vm: LoginViewModel = viewModel()
) {
    val ui by vm.ui.collectAsStateWithLifecycle()

    // Navegación one-shot
    LaunchedEffect(Unit) {
        vm.navigateToMenu.collect {
            onLoginSuccess()
        }
    }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text(stringResource(R.string.login_title)) }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StandardTextField(
                value = ui.email,
                onValueChange = vm::onEmailChange,
                label = stringResource(R.string.email_label),
                isError = ui.emailError != null,
                errorText = ui.emailError
            )
            StandardTextField(
                value = ui.password,
                onValueChange = vm::onPasswordChange,
                label = stringResource(R.string.password_label),
                isError = ui.passwordError != null,
                errorText = ui.passwordError,
                visualTransformation = PasswordVisualTransformation()
            )

            if (!ui.message.isNullOrBlank()) {
                Text(ui.message!!)
            }

            PrimaryButton(
                text = if (ui.isLoading) stringResource(R.string.login_loading)
                else stringResource(R.string.login_button),
                onClick = vm::onLogin,
                enabled = !ui.isLoading,
                modifier = Modifier.fillMaxWidth()
            )

            // Acciones secundarias como enlaces
            TertiaryButton(
                text = stringResource(R.string.create_account_link),
                onClick = onNavigateToRegister,
                modifier = Modifier.fillMaxWidth()
            )
            TertiaryButton(
                text = stringResource(R.string.forgot_password_link),
                onClick = onNavigateToRecover,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}


