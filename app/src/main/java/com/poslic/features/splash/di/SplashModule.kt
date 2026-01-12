package com.poslic.features.splash.di

import com.poslic.features.splash.presentation.SplashViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val splashModule = module {
    // ViewModel
    viewModelOf(::SplashViewModel)
}
