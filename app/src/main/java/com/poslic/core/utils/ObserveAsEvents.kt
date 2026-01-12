package com.poslic.core.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.flow.Flow

/**
 * Lifecycle-aware effect collector for MVI Effects.
 *
 * This composable ensures that effects are only processed when the screen is visible
 * (STARTED state). This prevents crashes if navigation events fire while the app is
 * in the background.
 *
 * MANDATORY: Use this instead of LaunchedEffect for collecting ViewModel effects.
 *
 * Example - DO NOT:
 * ```kotlin
 * // Not lifecycle-aware, can cause crashes
 * LaunchedEffect(Unit) {
 *     viewModel.effect.collectLatest { effect ->
 *         when (effect) { ... }
 *     }
 * }
 * ```
 *
 * Example - DO:
 * ```kotlin
 * ObserveAsEvents(viewModel.effect) { effect ->
 *     when (effect) {
 *         is MyScreenEffect.NavigateToSuccess -> navController.navigate(Routes.success)
 *         is MyScreenEffect.ShowToast -> Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
 *     }
 * }
 * ```
 */
@Composable
fun <T> ObserveAsEvents(
    flow: Flow<T>,
    onEvent: (T) -> Unit
) {
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(flow, lifecycleOwner.lifecycle) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            flow.collect { event ->
                onEvent(event)
            }
        }
    }
}

/**
 * Variant that allows specifying the minimum lifecycle state.
 */
@Composable
fun <T> ObserveAsEvents(
    flow: Flow<T>,
    minActiveState: Lifecycle.State = Lifecycle.State.STARTED,
    onEvent: (T) -> Unit
) {
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(flow, lifecycleOwner.lifecycle) {
        lifecycleOwner.repeatOnLifecycle(minActiveState) {
            flow.collect { event ->
                onEvent(event)
            }
        }
    }
}
