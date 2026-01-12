package com.poslic.features.auth.di

import com.poslic.features.auth.data.repository.AuthRepositoryImpl
import com.poslic.features.auth.domain.repository.AuthRepository
import com.poslic.features.auth.domain.usecase.ChangePasswordUseCase
import com.poslic.features.auth.domain.usecase.CheckEmailVerificationUseCase
import com.poslic.features.auth.domain.usecase.GetCurrentUserUseCase
import com.poslic.features.auth.domain.usecase.LoginUseCase
import com.poslic.features.auth.domain.usecase.LogoutUseCase
import com.poslic.features.auth.domain.usecase.RegisterUseCase
import com.poslic.features.auth.domain.usecase.SendPasswordResetEmailUseCase
import com.poslic.features.auth.domain.usecase.SendVerificationEmailUseCase
import com.poslic.features.auth.presentation.change_password.ChangePasswordViewModel
import com.poslic.features.auth.presentation.email_verification.EmailVerificationViewModel
import com.poslic.features.auth.presentation.forgot_password.ForgotPasswordViewModel
import com.poslic.features.auth.presentation.login.LoginViewModel
import com.poslic.features.auth.presentation.register.RegisterViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val authModule = module {
    // Repository
    singleOf(::AuthRepositoryImpl) bind AuthRepository::class

    // Use Cases
    factoryOf(::GetCurrentUserUseCase)
    factoryOf(::LoginUseCase)
    factoryOf(::RegisterUseCase)
    factoryOf(::LogoutUseCase)
    factoryOf(::SendPasswordResetEmailUseCase)
    factoryOf(::ChangePasswordUseCase)
    factoryOf(::CheckEmailVerificationUseCase)
    factoryOf(::SendVerificationEmailUseCase)

    // ViewModels
    viewModelOf(::LoginViewModel)
    viewModelOf(::RegisterViewModel)
    viewModelOf(::ForgotPasswordViewModel)
    viewModelOf(::ChangePasswordViewModel)
    viewModelOf(::EmailVerificationViewModel)
}
