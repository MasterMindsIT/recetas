package com.nutriweek.app.feature_menu.iu
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.IconButton
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nutriweek.app.core.model.Day
import com.nutriweek.app.core.model.Day.Companion.WEEKDAYS
import com.nutriweek.app.core.iu.WeeklyMenuTable
import com.nutriweek.app.feature_menu.presentation.MenuViewModel
import com.nutriweek.app.R
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import com.nutriweek.app.core.iu.ConfirmDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    onNavigateToRecipe: (id: String) -> Unit,
    modifier: Modifier = Modifier,
    vm: MenuViewModel = viewModel(),
    onLogout: () -> Unit
) {
    val uiState by vm.uiState.collectAsStateWithLifecycle()
    var showLogoutConfirm by remember { mutableStateOf(false) }

    // Recoger evento de navegación one-shot desde el VM
    LaunchedEffect(Unit) {
        vm.navigateToRecipe.collect { id ->
            onNavigateToRecipe(id)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.menu_title)) },
                actions = {
                    IconButton(onClick = { showLogoutConfirm = true }) {
                        Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = stringResource(R.string.back))
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Fila con el combo de días (Lun–Vie)
            DaySelectorRow(
                selectedDay = uiState.selectedDay,
                onDaySelected = vm::onDayChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            )

            Spacer(Modifier.height(4.dp))

            // Tabla estilo listado (5 filas)
            WeeklyMenuTable(
                entries = uiState.entries,
                selectedDay = uiState.selectedDay,
                onOpenRecipe = vm::onOpenRecipe,
                modifier = Modifier.weight(1f)
            )
        }
    }
    if (showLogoutConfirm) {
        ConfirmDialog(
            title = "Cerrar sesión",
            message = "¿Seguro que quieres cerrar sesión?",
            confirmLabel = "Sí",
            cancelLabel = "No",
            onConfirm = {
                showLogoutConfirm = false
                onLogout()
            },
            onCancel = { showLogoutConfirm = false }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DaySelectorRow(
    selectedDay: Day,
    onDaySelected: (Day) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }


    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Día:",
            modifier = Modifier.padding(end = 12.dp)
        )
        Box(modifier = Modifier.weight(1f)) {
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedDay.fullLabel,
                    onValueChange = { /* readOnly */ },
                    readOnly = true,
                    label = { Text("Selecciona un día") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier
                        .menuAnchor(MenuAnchorType.PrimaryEditable)
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    WEEKDAYS.forEach { day ->
                        DropdownMenuItem(
                            text = { Text(day.fullLabel) },
                            onClick = {
                                onDaySelected(day)
                                expanded = false
                            }
                        )
                    }
                }
            }
        }
        Spacer(Modifier.width(12.dp))
    }
}


