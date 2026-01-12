package com.poslic.features.auth.presentation.email_verification

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.poslic.R
import com.poslic.core.ui.theme.Spacing
import com.poslic.core.utils.ObserveAsEvents
import com.poslic.features.auth.presentation.email_verification.contract.EmailVerificationEffect
import com.poslic.features.auth.presentation.email_verification.contract.EmailVerificationIntent
import org.koin.androidx.compose.koinViewModel

@Composable
fun EmailVerificationScreen(
    email: String,
    onNavigateToMain: () -> Unit,
    onNavigateToLogin: () -> Unit,
    viewModel: EmailVerificationViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // Set email when screen is first displayed
    LaunchedEffect(email) {
        if (email.isNotEmpty()) {
            viewModel.onIntent(EmailVerificationIntent.SetEmail(email))
        }
    }

    ObserveAsEvents(viewModel.effect) { effect ->
        when (effect) {
            EmailVerificationEffect.NavigateToMain -> onNavigateToMain()
            EmailVerificationEffect.NavigateToLogin -> onNavigateToLogin()
            EmailVerificationEffect.ShowResendSuccess -> {
                Toast.makeText(
                    context,
                    context.getString(R.string.verification_email_resent),
                    Toast.LENGTH_LONG
                ).show()
            }
            is EmailVerificationEffect.ShowError -> {
                Toast.makeText(context, effect.error.messageResId, Toast.LENGTH_LONG).show()
            }
        }
    }

    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(Spacing.Default),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Email,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(100.dp)
            )

            Spacer(modifier = Modifier.height(Spacing.XL))

            Text(
                text = stringResource(R.string.verify_your_email),
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(Spacing.Default))

            Text(
                text = stringResource(R.string.verification_email_sent_description),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            if (state.email.isNotEmpty()) {
                Spacer(modifier = Modifier.height(Spacing.SM))

                Text(
                    text = state.email,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(Spacing.XL))

            // Primary action - continue to login after verification
            Button(
                onClick = onNavigateToLogin,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.continue_to_login))
            }

            Spacer(modifier = Modifier.height(Spacing.Default))

            // Secondary action - resend email if needed
            TextButton(
                onClick = { viewModel.onIntent(EmailVerificationIntent.ResendEmail) },
                enabled = state.resendCooldownSeconds == 0 && !state.isResending
            ) {
                if (state.isResending) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        strokeWidth = 2.dp
                    )
                } else if (state.resendCooldownSeconds > 0) {
                    Text(
                        stringResource(
                            R.string.resend_email_cooldown,
                            state.resendCooldownSeconds
                        )
                    )
                } else {
                    Text(stringResource(R.string.resend_verification_email))
                }
            }
        }
    }
}
