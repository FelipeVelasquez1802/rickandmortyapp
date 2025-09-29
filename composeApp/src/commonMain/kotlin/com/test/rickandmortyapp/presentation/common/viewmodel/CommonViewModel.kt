package com.test.rickandmortyapp.presentation.common.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

internal abstract class CommonViewModel<StateType, EventType>(
    private val initState: StateType
) : ViewModel() {
    protected val mutableState: MutableStateFlow<StateType> =
        MutableStateFlow(initState)
    val state: StateFlow<StateType> = mutableState
        .onStart {
            onStart()
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = initState,
        )

    protected val channelEvent: Channel<EventType> = Channel()
    val channel: ReceiveChannel<EventType> = channelEvent

    protected open fun onStart() {

    }

    protected fun launch(
        context: CoroutineContext = Dispatchers.Default,
        request: suspend () -> Unit
    ) {
        viewModelScope.launch(context) {
            request()
        }
    }
}