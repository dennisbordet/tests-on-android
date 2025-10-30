package com.dbordet.gcd.ui.gcd

data class GCDState(
    val number1: String = "",
    val number2: String = "",
    val gcdResult: Int? = null,
    val isCoPrime: Boolean = false,
)
