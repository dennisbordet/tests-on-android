package com.dbordet.gcd.ui.gcd

import androidx.lifecycle.ViewModel
import com.dbordet.gcd.domain.GCDCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class GCDViewModel(
    private val gcdCalculator: GCDCalculator,
    initialGCDState: GCDState
) : ViewModel() {
    private val _state: MutableStateFlow<GCDState> = MutableStateFlow(initialGCDState)
    val state: StateFlow<GCDState> = _state

    fun handleEvent(event: GCDEvent) {
        when (event) {
            is GCDEvent.Number1Changed -> {
                _state.update { it.copy(number1 = event.newNumber, gcdResult = null) }
            }

            is GCDEvent.Number2Changed -> {
                _state.update { it.copy(number2 = event.newNumber, gcdResult = null) }
            }

            is GCDEvent.CalculateGCD -> {
                val a = state.value.number1.toIntOrNull() ?: return
                val b = state.value.number2.toIntOrNull() ?: return
                val result = gcdCalculator.calculateGcd(a, b)
                _state.update { it.copy(gcdResult = result, isCoPrime = result == 1) }
            }
        }
    }
}
