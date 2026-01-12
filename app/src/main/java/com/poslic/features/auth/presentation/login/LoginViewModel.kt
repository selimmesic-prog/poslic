package com.poslic.features.auth.presentation.login

import android.util.Log
import com.poslic.core.presentation.BaseViewModel
import com.poslic.core.utils.isValidEmail
import com.poslic.features.auth.domain.usecase.CheckEmailVerificationUseCase
import com.poslic.features.auth.domain.usecase.LoginUseCase
import com.poslic.features.auth.presentation.login.contract.LoginEffect
import com.poslic.features.auth.presentation.login.contract.LoginIntent
import com.poslic.features.auth.presentation.login.contract.LoginState
import com.poslic.features.auth.presentation.model.AuthError
import com.poslic.features.auth.presentation.model.ValidationError

class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val checkEmailVerificationUseCase: CheckEmailVerificationUseCase
) : BaseViewModel<LoginState, LoginIntent, LoginEffect>(LoginState()) {

    companion object {
        private const val TAG = "LoginViewModel"
    }

    override fun onIntent(intent: LoginIntent) {
        when (intent) {
            is LoginIntent.OnEmailChanged -> onEmailChanged(intent.email)
            is LoginIntent.OnPasswordChanged -> onPasswordChanged(intent.password)
            is LoginIntent.OnLoginClicked -> onLoginClicked()
            is LoginIntent.OnRegisterClicked -> setEffect { LoginEffect.NavigateToRegister }
            is LoginIntent.OnForgotPasswordClicked -> setEffect { LoginEffect.NavigateToForgotPassword }
        }
    }

    private fun onEmailChanged(email: String) {
        setState {
            copy(
                email = email,
                emailError = null
            )
        }
    }

    private fun onPasswordChanged(password: String) {
        setState {
            copy(
                password = password,
                passwordError = null
            )
        }
    }

    private fun onLoginClicked() {
        val state = currentState

        // Validate
        val emailError = validateEmail(state.email)
        val passwordError = validatePassword(state.password)

        if (emailError != null || passwordError != null) {
            setState {
                copy(
                    emailError = emailError,
                    passwordError = passwordError
                )
            }
            return
        }

        // Perform login
        login(state.email, state.password)
    }

    private fun login(email: String, password: String) {
        Log.d(TAG, "Attempting login for email: $email")
        launch(
            onError = { error ->
                Log.e(TAG, "Login failed (launch error): ${error.message}", error)
                setState { copy(isLoading = false) }
                setEffect { LoginEffect.ShowError(AuthError.fromException(error)) }
            }
        ) {
            setState { copy(isLoading = true) }

            val result = loginUseCase(LoginUseCase.Params(email, password))

            result.fold(
                onSuccess = {
                    Log.d(TAG, "Login successful for email: $email")
                    // Check if email is verified
                    val verificationResult = checkEmailVerificationUseCase()
                    verificationResult.fold(
                        onSuccess = { isVerified ->
                            Log.d(TAG, "Email verification status: $isVerified")
                            setState { copy(isLoading = false) }
                            if (isVerified) {
                                setEffect { LoginEffect.NavigateToMain }
                            } else {
                                setEffect { LoginEffect.NavigateToEmailVerification(email) }
                            }
                        },
                        onFailure = { verifyError ->
                            Log.w(TAG, "Email verification check failed: ${verifyError.message}", verifyError)
                            setState { copy(isLoading = false) }
                            // On verification check failure, navigate to email verification
                            setEffect { LoginEffect.NavigateToEmailVerification(email) }
                        }
                    )
                },
                onFailure = { error ->
                    Log.e(TAG, "Login failed: ${error.message}", error)
                    setState { copy(isLoading = false) }
                    setEffect { LoginEffect.ShowError(AuthError.fromException(error)) }
                }
            )
        }
    }

    private fun validateEmail(email: String): ValidationError? {
        return when {
            email.isBlank() -> ValidationError.EmailRequired
            !email.isValidEmail() -> ValidationError.EmailInvalid
            else -> null
        }
    }

    private fun validatePassword(password: String): ValidationError? {
        return when {
            password.isBlank() -> ValidationError.PasswordRequired
            password.length < 6 -> ValidationError.PasswordTooShort
            else -> null
        }
    }
}
