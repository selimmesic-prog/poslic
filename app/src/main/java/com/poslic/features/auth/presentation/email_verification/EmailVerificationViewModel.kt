package com.poslic.features.auth.presentation.email_verification

import androidx.lifecycle.viewModelScope
import com.poslic.core.presentation.BaseViewModel
import com.poslic.features.auth.domain.usecase.CheckEmailVerificationUseCase
import com.poslic.features.auth.domain.usecase.LogoutUseCase
import com.poslic.features.auth.domain.usecase.SendVerificationEmailUseCase
import com.poslic.features.auth.presentation.email_verification.contract.EmailVerificationEffect
import com.poslic.features.auth.presentation.email_verification.contract.EmailVerificationIntent
import com.poslic.features.auth.presentation.email_verification.contract.EmailVerificationState
import com.poslic.features.auth.presentation.model.AuthError
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class EmailVerificationViewModel(
    private val checkEmailVerificationUseCase: CheckEmailVerificationUseCase,
    private val sendVerificationEmailUseCase: SendVerificationEmailUseCase,
    private val logoutUseCase: LogoutUseCase
) : BaseViewModel<EmailVerificationState, EmailVerificationIntent, EmailVerificationEffect>(
    EmailVerificationState()
) {

    private var pollingJob: Job? = null
    private var cooldownJob: Job? = null

    companion object {
        private const val POLLING_INTERVAL_MS = 3000L
        private const val RESEND_COOLDOWN_SECONDS = 60
    }

    override fun onIntent(intent: EmailVerificationIntent) {
        when (intent) {
            is EmailVerificationIntent.SetEmail -> setState { copy(email = intent.email) }
            is EmailVerificationIntent.StartPolling -> startPolling()
            is EmailVerificationIntent.StopPolling -> stopPolling()
            is EmailVerificationIntent.ResendEmail -> resendEmail()
            is EmailVerificationIntent.CheckNow -> checkVerification()
            is EmailVerificationIntent.OnLogoutClicked -> logout()
        }
    }

    private fun startPolling() {
        if (pollingJob?.isActive == true) return

        pollingJob = viewModelScope.launch {
            while (isActive) {
                checkVerification()
                delay(POLLING_INTERVAL_MS)
            }
        }
    }

    private fun stopPolling() {
        pollingJob?.cancel()
        pollingJob = null
    }

    private fun checkVerification() {
        launch(
            onError = { }
        ) {
            setState { copy(isChecking = true) }

            val result = checkEmailVerificationUseCase()

            result.fold(
                onSuccess = { isVerified ->
                    setState { copy(isChecking = false) }
                    if (isVerified) {
                        stopPolling()
                        setEffect { EmailVerificationEffect.NavigateToMain }
                    }
                },
                onFailure = {
                    setState { copy(isChecking = false) }
                }
            )
        }
    }

    private fun resendEmail() {
        if (currentState.resendCooldownSeconds > 0 || currentState.isResending) return
        if (currentState.email.isEmpty()) return

        launch(
            onError = { error ->
                setState { copy(isResending = false) }
                setEffect { EmailVerificationEffect.ShowError(AuthError.fromException(error)) }
            }
        ) {
            setState { copy(isResending = true) }

            val result = sendVerificationEmailUseCase(
                SendVerificationEmailUseCase.Params(currentState.email)
            )

            result.fold(
                onSuccess = {
                    setState { copy(isResending = false) }
                    setEffect { EmailVerificationEffect.ShowResendSuccess }
                    startCooldown()
                },
                onFailure = { error ->
                    setState { copy(isResending = false) }
                    setEffect { EmailVerificationEffect.ShowError(AuthError.fromException(error)) }
                }
            )
        }
    }

    private fun startCooldown() {
        cooldownJob?.cancel()
        cooldownJob = viewModelScope.launch {
            for (seconds in RESEND_COOLDOWN_SECONDS downTo 1) {
                setState { copy(resendCooldownSeconds = seconds) }
                delay(1000L)
            }
            setState { copy(resendCooldownSeconds = 0) }
        }
    }

    private fun logout() {
        launch(
            onError = { error ->
                setEffect { EmailVerificationEffect.ShowError(AuthError.fromException(error)) }
            }
        ) {
            stopPolling()
            logoutUseCase()
            setEffect { EmailVerificationEffect.NavigateToLogin }
        }
    }

    override fun onCleared() {
        super.onCleared()
        pollingJob?.cancel()
        cooldownJob?.cancel()
    }
}
