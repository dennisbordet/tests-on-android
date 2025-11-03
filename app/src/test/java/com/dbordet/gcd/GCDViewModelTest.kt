package com.dbordet.gcd

import com.dbordet.gcd.domain.GCDCalculator
import com.dbordet.gcd.ui.gcd.GCDEvent
import com.dbordet.gcd.ui.gcd.GCDState
import com.dbordet.gcd.ui.gcd.GCDViewModel
import io.mockk.every
import io.mockk.mockkClass
import org.junit.Rule
import org.junit.Test
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import org.koin.test.KoinTestRule
import org.koin.test.inject
import org.koin.test.mock.MockProviderRule
import org.koin.test.mock.declare
import org.koin.test.mock.declareMock
import kotlin.test.assertEquals

class GCDViewModelTest : KoinTest {
    @get:Rule
    val koinTestRule =
        KoinTestRule.create {
            modules(
                module {
                    declareMock<GCDCalculator>()
                    factoryOf(::GCDState)
                    factoryOf(::GCDViewModel)
                },
            )
        }

    @get:Rule
    val mockProvider = MockProviderRule.create { clazz -> mockkClass(clazz, relaxed = true) }

    @Test
    fun `GIVEN state with numbers AND calculator returns 1 WHEN vm receives GCDevent THEN state is coprime`() {
        // Given
        declare { GCDState(
            number1 = "8",
            number2 = "15",
            gcdResult = null,
            isCoPrime = false,
        ) }
        every { get<GCDCalculator>().calculateGcd(any(),15) } answers { 1+1 }
        val viewModel by inject<GCDViewModel>()

        // When
        viewModel.handleEvent(GCDEvent.CalculateGCD)

        // Then
        val state = viewModel.state.value
        assertEquals(
            expected = true,
            actual = state.isCoPrime,
        )
    }
}
