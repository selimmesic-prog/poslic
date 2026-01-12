package com.poslic.features.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import com.poslic.R
import com.poslic.core.ui.theme.Spacing

/**
 * Dialog for entering a counteroffer price when applying to a job.
 */
@Composable
fun CounterOfferDialog(
    originalPrice: Int,
    proposedPrice: String,
    onPriceChanged: (String) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(stringResource(R.string.counteroffer_title))
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(Spacing.MD)
            ) {
                Text(
                    text = stringResource(R.string.counteroffer_description, originalPrice),
                    style = MaterialTheme.typography.bodyMedium
                )

                OutlinedTextField(
                    value = proposedPrice,
                    onValueChange = { newValue ->
                        // Only allow digits
                        if (newValue.isEmpty() || newValue.matches(Regex("^\\d+$"))) {
                            onPriceChanged(newValue)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(stringResource(R.string.your_price_label)) },
                    suffix = { Text("KM") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                enabled = proposedPrice.toIntOrNull() != null && proposedPrice.toInt() > 0
            ) {
                Text(stringResource(R.string.apply_with_counteroffer))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel))
            }
        }
    )
}
