package com.dbordet.gcd.ui.gcd

sealed class GCDEvent {
    data class Number1Changed(
        val newNumber: String,
    ) : GCDEvent()

    data class Number2Changed(
        val newNumber: String,
    ) : GCDEvent()

    data object CalculateGCD : GCDEvent()
}