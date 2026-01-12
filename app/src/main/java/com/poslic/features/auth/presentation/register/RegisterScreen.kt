package com.poslic.features.auth.presentation.register

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.poslic.R
import com.poslic.core.ui.components.PoslicButton
import com.poslic.core.ui.components.PoslicPasswordField
import com.poslic.core.ui.components.PoslicTextField
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.core.utils.ObserveAsEvents
import com.poslic.features.auth.presentation.model.ValidationError
import com.poslic.features.auth.presentation.register.contract.RegisterEffect
import com.poslic.features.auth.presentation.register.contract.RegisterIntent
import com.poslic.features.auth.presentation.register.contract.RegisterState
import org.koin.androidx.compose.koinViewModel

@Composable
fun RegisterScreen(
    onNavigateToEmailVerification: (email: String) -> Unit,
    onNavigateToLogin: () -> Unit,
    viewModel: RegisterViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // Handle effects
    ObserveAsEvents(viewModel.effect) { effect ->
        when (effect) {
            is RegisterEffect.NavigateToEmailVerification -> onNavigateToEmailVerification(effect.email)
            is RegisterEffect.NavigateToLogin -> onNavigateToLogin()
            is RegisterEffect.ShowError -> {
                Toast.makeText(
                    context,
                    context.getString(effect.error.messageResId),
                    Toast.LENGTH_LONG
                ).show()
            }
            is RegisterEffect.ShowSuccess -> {
                Toast.makeText(
                    context,
                    context.getString(effect.messageResId),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    RegisterScreenContent(
        state = state,
        onIntent = viewModel::onIntent
    )
}

@Composable
private fun RegisterScreenContent(
    state: RegisterState,
    onIntent: (RegisterIntent) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(Spacing.Default)
                .imePadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(Spacing.XL))

            // Header
            Text(
                text = stringResource(R.string.create_account),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(Spacing.XL))

            // First Name & Last Name Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.SM)
            ) {
                PoslicTextField(
                    value = state.firstName,
                    onValueChange = { onIntent(RegisterIntent.OnFirstNameChanged(it)) },
                    label = stringResource(R.string.first_name),
                    error = state.firstNameError?.toErrorString(),
                    imeAction = ImeAction.Next,
                    modifier = Modifier.weight(1f)
                )

                PoslicTextField(
                    value = state.lastName,
                    onValueChange = { onIntent(RegisterIntent.OnLastNameChanged(it)) },
                    label = stringResource(R.string.last_name),
                    error = state.lastNameError?.toErrorString(),
                    imeAction = ImeAction.Next,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(Spacing.Default))

            // Email Field
            PoslicTextField(
                value = state.email,
                onValueChange = { onIntent(RegisterIntent.OnEmailChanged(it)) },
                label = stringResource(R.string.email),
                error = state.emailError?.toErrorString(),
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(Spacing.Default))

            // Phone Field
            PoslicTextField(
                value = state.phone,
                onValueChange = { onIntent(RegisterIntent.OnPhoneChanged(it)) },
                label = stringResource(R.string.phone),
                placeholder = stringResource(R.string.phone_placeholder),
                error = state.phoneError?.toErrorString(),
                keyboardType = KeyboardType.Phone,
                imeAction = ImeAction.Next,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(Spacing.Default))

            // Password Field
            PoslicPasswordField(
                value = state.password,
                onValueChange = { onIntent(RegisterIntent.OnPasswordChanged(it)) },
                label = stringResource(R.string.password),
                error = state.passwordError?.toErrorString(),
                imeAction = ImeAction.Next,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(Spacing.Default))

            // Confirm Password Field
            PoslicPasswordField(
                value = state.confirmPassword,
                onValueChange = { onIntent(RegisterIntent.OnConfirmPasswordChanged(it)) },
                label = stringResource(R.string.confirm_password),
                error = state.confirmPasswordError?.toErrorString(),
                imeAction = ImeAction.Done,
                onImeAction = { onIntent(RegisterIntent.OnRegisterClicked) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(Spacing.XL))

            // Register Button
            PoslicButton(
                text = stringResource(R.string.register_button),
                onClick = { onIntent(RegisterIntent.OnRegisterClicked) },
                isLoading = state.isLoading,
                enabled = !state.isLoading,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f))

            // Login Link
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.have_account),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                TextButton(
                    onClick = { onIntent(RegisterIntent.OnLoginClicked) }
                ) {
                    Text(
                        text = stringResource(R.string.login),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(Spacing.Default))
        }
    }
}

@Composable
private fun ValidationError.toErrorString(): String {
    return stringResource(messageResId)
}
