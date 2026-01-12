package com.poslic.features.splash.presentation.contract

/**
 * User intents/actions for Splash Screen
 */
sealed interface SplashIntent {
    data object CheckAuthState : SplashIntent
}
