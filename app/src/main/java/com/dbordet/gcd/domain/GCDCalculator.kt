package com.dbordet.gcd.domain

class GCDCalculator {
    fun calculateGcd(
        a: Int,
        b: Int,
    ): Int = if (b == 0) a else calculateGcd(b, a % b)
}