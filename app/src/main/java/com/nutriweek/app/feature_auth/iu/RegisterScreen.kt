package com.nutriweek.app.feature_auth.iu

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nutriweek.app.R
import com.nutriweek.app.core.iu.InfoDialog
import com.nutriweek.app.core.iu.PrimaryButton
import com.nutriweek.app.core.iu.StandardTextField
import com.nutriweek.app.feature_auth.presentation.RegisterViewModel
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    onBackToLogin: () -> Unit,
    vm: RegisterViewModel = viewModel()
) {
    val ui by vm.ui.collectAsStateWithLifecycle()
    var showDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        vm.backToLogin.collect {
            showDialog = true
        }
    }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text(stringResource(R.string.register_title)) }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StandardTextField(
                value = ui.name,
                onValueChange = vm::onNameChange,
                label = stringResource(R.string.name_label),
                isError = ui.nameError != null,
                errorText = ui.nameError
            )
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
            StandardTextField(
                value = ui.confirm,
                onValueChange = vm::onConfirmChange,
                label = stringResource(R.string.confirm_password_label),
                isError = ui.confirmError != null,
                errorText = ui.confirmError,
                visualTransformation = PasswordVisualTransformation()
            )

            if (!ui.message.isNullOrBlank()) {
                Text(ui.message!!)
            }

            PrimaryButton(
                text = if (ui.isLoading) stringResource(R.string.register_loading)
                else stringResource(R.string.register_button),
                onClick = vm::onRegister,
                enabled = !ui.isLoading,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
    if (showDialog) {
        InfoDialog(
            title = stringResource(R.string.register_title),
            message = stringResource(R.string.recover_sent) /* o crea un string "Cuenta creada" */,
            confirmLabel = stringResource(R.string.back),
            onDismiss = {
                showDialog = false
                onBackToLogin()
            }
        )
    }
}
