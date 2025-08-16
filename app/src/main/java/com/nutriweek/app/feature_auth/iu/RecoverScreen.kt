package com.nutriweek.app.feature_auth.iu

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nutriweek.app.R
import com.nutriweek.app.core.ui.InfoDialog
import com.nutriweek.app.core.ui.PrimaryButton
import com.nutriweek.app.core.ui.StandardTextField
import com.nutriweek.app.feature_auth.presentation.RecoverViewModel
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecoverScreen(
    onBackToLogin: () -> Unit,
    vm: RecoverViewModel = viewModel()
) {
    val ui by vm.ui.collectAsStateWithLifecycle()
    var showDialog by remember { mutableStateOf(false) }
    val recoverSentText = stringResource(R.string.recover_sent)
    LaunchedEffect(ui.message) {
        if (ui.message == recoverSentText) {
            showDialog = true
        }
    }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text(stringResource(R.string.recover_title)) }) }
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

            if (!ui.message.isNullOrBlank()) {
                Text(ui.message!!)
            }

            PrimaryButton(
                text = if (ui.isLoading) stringResource(R.string.recover_loading)
                else stringResource(R.string.recover_button),
                onClick = vm::onRecover,
                enabled = !ui.isLoading,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
    if (showDialog) {
        InfoDialog(
            title = stringResource(R.string.recover_title),
            message = stringResource(R.string.recover_sent),
            confirmLabel = stringResource(R.string.back),
            onDismiss = {
                showDialog = false
                onBackToLogin()
            }
        )
    }
}
