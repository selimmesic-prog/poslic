package com.poslic.features.auth.presentation.login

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
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.poslic.R
import com.poslic.core.ui.components.PoslicButton
import com.poslic.core.ui.components.PoslicPasswordField
import com.poslic.core.ui.components.PoslicTextField
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.core.utils.ObserveAsEvents
import com.poslic.features.auth.presentation.login.contract.LoginEffect
import com.poslic.features.auth.presentation.login.contract.LoginIntent
import com.poslic.features.auth.presentation.login.contract.LoginState
import com.poslic.features.auth.presentation.model.ValidationError
import org.koin.androidx.compose.koinViewModel

@Composable
fun LoginScreen(
    onNavigateToMain: () -> Unit,
    onNavigateToEmailVerification: (email: String) -> Unit,
    onNavigateToRegister: () -> Unit,
    onNavigateToForgotPassword: () -> Unit,
    viewModel: LoginViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // Handle effects
    ObserveAsEvents(viewModel.effect) { effect ->
        when (effect) {
            is LoginEffect.NavigateToMain -> onNavigateToMain()
            is LoginEffect.NavigateToEmailVerification -> onNavigateToEmailVerification(effect.email)
            is LoginEffect.NavigateToRegister -> onNavigateToRegister()
            is LoginEffect.NavigateToForgotPassword -> onNavigateToForgotPassword()
            is LoginEffect.ShowError -> {
                Toast.makeText(
                    context,
                    context.getString(effect.error.messageResId),
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    LoginScreenContent(
        state = state,
        onIntent = viewModel::onIntent
    )
}

@Composable
private fun LoginScreenContent(
    state: LoginState,
    onIntent: (LoginIntent) -> Unit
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
            Spacer(modifier = Modifier.height(Spacing.XXXL))

            // Logo and App Name
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.displayMedium,
                color = Primary,
                fontWeight = FontWeight.Bold,
                fontSize = 40.sp
            )

            Spacer(modifier = Modifier.height(Spacing.SM))

            Text(
                text = stringResource(R.string.app_motto),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(Spacing.XXXL))

            // Login Form
            Text(
                text = stringResource(R.string.login),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(Spacing.XL))

            // Email Field
            PoslicTextField(
                value = state.email,
                onValueChange = { onIntent(LoginIntent.OnEmailChanged(it)) },
                label = stringResource(R.string.email),
                error = state.emailError?.toErrorString(),
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(Spacing.Default))

            // Password Field
            PoslicPasswordField(
                value = state.password,
                onValueChange = { onIntent(LoginIntent.OnPasswordChanged(it)) },
                label = stringResource(R.string.password),
                error = state.passwordError?.toErrorString(),
                imeAction = ImeAction.Done,
                onImeAction = { onIntent(LoginIntent.OnLoginClicked) },
                modifier = Modifier.fillMaxWidth()
            )

            // Forgot Password
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = { onIntent(LoginIntent.OnForgotPasswordClicked) }
                ) {
                    Text(
                        text = stringResource(R.string.forgot_password),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(Spacing.XL))

            // Login Button
            PoslicButton(
                text = stringResource(R.string.login_button),
                onClick = { onIntent(LoginIntent.OnLoginClicked) },
                isLoading = state.isLoading,
                enabled = !state.isLoading,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f))

            // Register Link
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.no_account),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                TextButton(
                    onClick = { onIntent(LoginIntent.OnRegisterClicked) }
                ) {
                    Text(
                        text = stringResource(R.string.register),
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
