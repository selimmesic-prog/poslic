package com.poslic.core.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.poslic.core.ui.theme.ComponentSize
import com.poslic.core.ui.theme.CornerRadius
import com.poslic.core.ui.theme.Spacing

enum class PoslicButtonType {
    Primary,
    Secondary,
    Outlined,
    Text
}

enum class PoslicButtonSize {
    Small,
    Medium,
    Large
}

@Composable
fun PoslicButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    type: PoslicButtonType = PoslicButtonType.Primary,
    size: PoslicButtonSize = PoslicButtonSize.Medium,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    fullWidth: Boolean = true
) {
    val height = when (size) {
        PoslicButtonSize.Small -> ComponentSize.ButtonHeightSmall
        PoslicButtonSize.Medium -> ComponentSize.ButtonHeight
        PoslicButtonSize.Large -> ComponentSize.ButtonHeightLarge
    }

    val shape = RoundedCornerShape(CornerRadius.SM)

    val buttonModifier = modifier
        .height(height)
        .then(if (fullWidth) Modifier.fillMaxWidth() else Modifier)

    when (type) {
        PoslicButtonType.Primary -> {
            Button(
                onClick = onClick,
                modifier = buttonModifier,
                enabled = enabled && !isLoading,
                shape = shape,
                contentPadding = PaddingValues(horizontal = Spacing.Default),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                ButtonContent(text = text, isLoading = isLoading, contentColor = MaterialTheme.colorScheme.onPrimary)
            }
        }

        PoslicButtonType.Secondary -> {
            Button(
                onClick = onClick,
                modifier = buttonModifier,
                enabled = enabled && !isLoading,
                shape = shape,
                contentPadding = PaddingValues(horizontal = Spacing.Default),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                )
            ) {
                ButtonContent(text = text, isLoading = isLoading, contentColor = MaterialTheme.colorScheme.onSecondary)
            }
        }

        PoslicButtonType.Outlined -> {
            OutlinedButton(
                onClick = onClick,
                modifier = buttonModifier,
                enabled = enabled && !isLoading,
                shape = shape,
                contentPadding = PaddingValues(horizontal = Spacing.Default),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.primary
                )
            ) {
                ButtonContent(text = text, isLoading = isLoading, contentColor = MaterialTheme.colorScheme.primary)
            }
        }

        PoslicButtonType.Text -> {
            TextButton(
                onClick = onClick,
                modifier = buttonModifier,
                enabled = enabled && !isLoading,
                contentPadding = PaddingValues(horizontal = Spacing.Default)
            ) {
                ButtonContent(text = text, isLoading = isLoading, contentColor = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
private fun ButtonContent(
    text: String,
    isLoading: Boolean,
    contentColor: Color
) {
    if (isLoading) {
        CircularProgressIndicator(
            color = contentColor,
            strokeWidth = 2.dp,
            modifier = Modifier.height(20.dp)
        )
    } else {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold
        )
    }
}
