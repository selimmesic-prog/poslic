package com.poslic.features.edit_job.di

import com.poslic.features.edit_job.presentation.EditJobViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/**
 * Koin DI module for Edit Job feature.
 */
val editJobModule = module {
    // ViewModels
    viewModelOf(::EditJobViewModel)
}
