package com.nutriweek.app.core.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.VisualTransformation

/**
 * Entrada de texto estándar con:
 * - Label
 * - Mensaje de error (opcional)
 * - readOnly opcional
 * - Trailing/Leading opcionales (si los necesitas, puedes crear sobrecargas)
 */

@Composable
fun StandardTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    errorText: String? = null,
    readOnly: Boolean = false,
    visualTransformation: VisualTransformation = VisualTransformation.None,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier.fillMaxWidth(),
        isError = isError,
        readOnly = readOnly,
        visualTransformation = visualTransformation,
        supportingText = {
            if (isError && !errorText.isNullOrBlank()) Text(errorText)
        }
    )
}


