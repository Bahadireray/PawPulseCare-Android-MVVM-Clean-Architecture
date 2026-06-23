package com.example.pawpulsecare.core.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pawpulsecare.core.error.ErrorMapper
import com.example.pawpulsecare.core.ui.UiText
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel<S : UiState, E : UiEvent>(initialState: S) : ViewModel() {
    private val _uiState = MutableStateFlow(initialState)
    val uiState: StateFlow<S> = _uiState

    private val messageChannel = Channel<UiText>(Channel.BUFFERED)
    val messages = messageChannel.receiveAsFlow()

    protected fun setState(reducer: S.() -> S) {
        _uiState.update { it.reducer() }
    }

    protected fun showMessage(uiText: UiText) {
        viewModelScope.launch { messageChannel.send(uiText) }
    }

    protected fun handleError(throwable: Throwable) {
        showMessage(ErrorMapper.map(throwable).message)
    }

    abstract fun onEvent(event: E)
}
