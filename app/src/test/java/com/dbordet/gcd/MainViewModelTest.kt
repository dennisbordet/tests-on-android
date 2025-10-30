package com.dbordet.gcd

import com.dbordet.gcd.domain.GCDCalculator
import com.dbordet.gcd.ui.gcd.MainViewModel
import io.mockk.mockkClass
import org.junit.Rule
import org.junit.Test
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.KoinTestRule
import org.koin.test.inject
import org.koin.test.mock.MockProviderRule
import org.koin.test.mock.declareMock

class MainViewModelTest : KoinTest {
    @get:Rule
    val koinTestRule =
        KoinTestRule.create {
            modules(
                module {
                    declareMock<GCDCalculator>()
                    factoryOf(::MainViewModel)
                },
            )
        }

    @get:Rule
    val mockProvider = MockProviderRule.create { clazz -> mockkClass(clazz, relaxed = true) }

    @Test
    fun `GIVEN  WHEN  THEN `() {
        // Given
        val viewModel by inject<MainViewModel>()
        // When
        // Then
    }
}
