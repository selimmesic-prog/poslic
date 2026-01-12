package com.poslic.features.auth.presentation.register

import android.util.Log
import com.poslic.core.presentation.BaseViewModel
import com.poslic.core.utils.isValidBiHPhoneNumber
import com.poslic.core.utils.isValidEmail
import com.poslic.core.utils.isValidPassword
import com.poslic.features.auth.domain.usecase.RegisterUseCase
import com.poslic.features.auth.presentation.model.AuthError
import com.poslic.features.auth.presentation.model.ValidationError
import com.poslic.features.auth.presentation.register.contract.RegisterEffect
import com.poslic.features.auth.presentation.register.contract.RegisterIntent
import com.poslic.features.auth.presentation.register.contract.RegisterState

class RegisterViewModel(
    private val registerUseCase: RegisterUseCase
) : BaseViewModel<RegisterState, RegisterIntent, RegisterEffect>(RegisterState()) {

    companion object {
        private const val TAG = "RegisterViewModel"
    }

    override fun onIntent(intent: RegisterIntent) {
        when (intent) {
            is RegisterIntent.OnFirstNameChanged -> onFirstNameChanged(intent.firstName)
            is RegisterIntent.OnLastNameChanged -> onLastNameChanged(intent.lastName)
            is RegisterIntent.OnEmailChanged -> onEmailChanged(intent.email)
            is RegisterIntent.OnPhoneChanged -> onPhoneChanged(intent.phone)
            is RegisterIntent.OnPasswordChanged -> onPasswordChanged(intent.password)
            is RegisterIntent.OnConfirmPasswordChanged -> onConfirmPasswordChanged(intent.confirmPassword)
            is RegisterIntent.OnRegisterClicked -> onRegisterClicked()
            is RegisterIntent.OnLoginClicked -> setEffect { RegisterEffect.NavigateToLogin }
        }
    }

    private fun onFirstNameChanged(firstName: String) {
        setState { copy(firstName = firstName, firstNameError = null) }
    }

    private fun onLastNameChanged(lastName: String) {
        setState { copy(lastName = lastName, lastNameError = null) }
    }

    private fun onEmailChanged(email: String) {
        setState { copy(email = email, emailError = null) }
    }

    private fun onPhoneChanged(phone: String) {
        // Ensure phone always starts with +387
        val formattedPhone = if (phone.startsWith("+387")) {
            phone
        } else if (phone.startsWith("+")) {
            "+387${phone.removePrefix("+")}"
        } else {
            "+387$phone"
        }
        setState { copy(phone = formattedPhone, phoneError = null) }
    }

    private fun onPasswordChanged(password: String) {
        setState { copy(password = password, passwordError = null) }
    }

    private fun onConfirmPasswordChanged(confirmPassword: String) {
        setState { copy(confirmPassword = confirmPassword, confirmPasswordError = null) }
    }

    private fun onRegisterClicked() {
        val state = currentState

        // Validate all fields
        val firstNameError = validateFirstName(state.firstName)
        val lastNameError = validateLastName(state.lastName)
        val emailError = validateEmail(state.email)
        val phoneError = validatePhone(state.phone)
        val passwordError = validatePassword(state.password)
        val confirmPasswordError = validateConfirmPassword(state.password, state.confirmPassword)

        val hasErrors = listOf(
            firstNameError,
            lastNameError,
            emailError,
            phoneError,
            passwordError,
            confirmPasswordError
        ).any { it != null }

        if (hasErrors) {
            setState {
                copy(
                    firstNameError = firstNameError,
                    lastNameError = lastNameError,
                    emailError = emailError,
                    phoneError = phoneError,
                    passwordError = passwordError,
                    confirmPasswordError = confirmPasswordError
                )
            }
            return
        }

        // Perform registration
        register()
    }

    private fun register() {
        val state = currentState
        Log.d(TAG, "Attempting registration for email: ${state.email}")

        launch(
            onError = { error ->
                Log.e(TAG, "Registration failed (launch error): ${error.message}", error)
                setState { copy(isLoading = false) }
                setEffect { RegisterEffect.ShowError(AuthError.fromRegistrationException(error)) }
            }
        ) {
            setState { copy(isLoading = true) }

            val result = registerUseCase(
                RegisterUseCase.Params(
                    email = state.email,
                    password = state.password,
                    firstName = state.firstName,
                    lastName = state.lastName,
                    phone = state.phone
                )
            )

            result.fold(
                onSuccess = {
                    Log.d(TAG, "Registration successful for email: ${state.email}")
                    setState { copy(isLoading = false) }
                    setEffect { RegisterEffect.ShowSuccess() }
                    setEffect { RegisterEffect.NavigateToEmailVerification(state.email) }
                },
                onFailure = { error ->
                    Log.e(TAG, "Registration failed: ${error.message}", error)
                    setState { copy(isLoading = false) }
                    setEffect { RegisterEffect.ShowError(AuthError.fromRegistrationException(error)) }
                }
            )
        }
    }

    private fun validateFirstName(firstName: String): ValidationError? {
        return when {
            firstName.isBlank() -> ValidationError.FirstNameRequired
            firstName.length < 2 -> ValidationError.FirstNameTooShort
            else -> null
        }
    }

    private fun validateLastName(lastName: String): ValidationError? {
        return when {
            lastName.isBlank() -> ValidationError.LastNameRequired
            lastName.length < 2 -> ValidationError.LastNameTooShort
            else -> null
        }
    }

    private fun validateEmail(email: String): ValidationError? {
        return when {
            email.isBlank() -> ValidationError.EmailRequired
            !email.isValidEmail() -> ValidationError.EmailInvalid
            else -> null
        }
    }

    private fun validatePhone(phone: String): ValidationError? {
        return when {
            phone.isBlank() || phone == "+387" -> ValidationError.PhoneRequired
            !phone.isValidBiHPhoneNumber() -> ValidationError.PhoneInvalid
            else -> null
        }
    }

    private fun validatePassword(password: String): ValidationError? {
        return when {
            password.isBlank() -> ValidationError.PasswordRequired
            !password.isValidPassword() -> ValidationError.PasswordTooShort
            else -> null
        }
    }

    private fun validateConfirmPassword(password: String, confirmPassword: String): ValidationError? {
        return when {
            confirmPassword.isBlank() -> ValidationError.ConfirmPasswordRequired
            confirmPassword != password -> ValidationError.PasswordsDoNotMatch
            else -> null
        }
    }
}
