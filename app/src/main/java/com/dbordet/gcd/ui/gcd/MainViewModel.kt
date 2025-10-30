package com.dbordet.gcd.ui.gcd

import androidx.lifecycle.ViewModel
import com.dbordet.gcd.domain.GCDCalculator
import com.dbordet.gcd.ui.gcd.GCDEvent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class MainViewModel(
    private val gcdCalculator: GCDCalculator,
) : ViewModel() {
    private val _state: MutableStateFlow<GCDState> = MutableStateFlow(GCDState())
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
