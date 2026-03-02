package com.example.mycounterappwithsateflow

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class IncrementCounterViewModel : ViewModel() {

    data class UiState(
        val isLoading: Boolean = false,
        val count: Int = 0
    )

    sealed interface UiEvent {
        data class Toast(val message: String) : UiEvent
    }

    sealed interface UiAction {
        data object CounterClickAction : UiAction
    }

    private val _uiState = MutableStateFlow<UiState>(UiState())
    val uiState = _uiState.asStateFlow()

    private val _uiEvent = MutableStateFlow<UiEvent?>(null)
    val uiEvent = _uiEvent.asStateFlow()

    fun onAction(action:UiAction){
        when(action){
            UiAction.CounterClickAction -> updateCounter()
        }
    }

    fun updateCounter() = viewModelScope.launch {
        _uiState.update { it.copy(isLoading = true) }
        delay(1000)
        _uiState.update {
            it.copy(
                isLoading = false,
                count = _uiState.value.count.plus(1)
            )
        }
    }

}