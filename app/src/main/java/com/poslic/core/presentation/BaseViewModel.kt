package com.poslic.core.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Base ViewModel implementing MVI (Model-View-Intent) pattern.
 *
 * @param State The UI state data class representing the screen state
 * @param Intent Sealed interface representing user actions/intents
 * @param Effect Sealed interface representing one-time side effects (navigation, toasts, etc.)
 */
abstract class BaseViewModel<State, Intent, Effect>(
    initialState: State
) : ViewModel() {

    private val _state = MutableStateFlow(initialState)
    val state: StateFlow<State> = _state.asStateFlow()

    private val _effect = Channel<Effect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    /**
     * Current state value for internal use
     */
    protected val currentState: State
        get() = _state.value

    /**
     * Handle incoming intents from the UI
     */
    abstract fun onIntent(intent: Intent)

    /**
     * Update state using a reducer function
     * Example: setState { copy(isLoading = true) }
     */
    protected fun setState(reducer: State.() -> State) {
        _state.update { it.reducer() }
    }

    /**
     * Emit a one-time side effect
     * Example: setEffect { NavigateToHome }
     */
    protected fun setEffect(builder: () -> Effect) {
        viewModelScope.launch {
            _effect.send(builder())
        }
    }

    /**
     * Launch a coroutine in viewModelScope with error handling
     */
    protected fun launch(
        onError: (Throwable) -> Unit = {},
        block: suspend () -> Unit
    ) {
        viewModelScope.launch {
            try {
                block()
            } catch (e: Exception) {
                onError(e)
            }
        }
    }
}
