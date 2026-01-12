package com.poslic.features.splash.presentation.contract

/**
 * One-time side effects for Splash Screen
 */
sealed interface SplashEffect {
    data object NavigateToMain : SplashEffect
    data object NavigateToLogin : SplashEffect
    data class NavigateToEmailVerification(val email: String) : SplashEffect
}
