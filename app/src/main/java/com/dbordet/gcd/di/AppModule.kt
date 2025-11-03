package com.dbordet.gcd.di

import com.dbordet.gcd.domain.GCDCalculator
import com.dbordet.gcd.ui.gcd.GCDState
import com.dbordet.gcd.ui.gcd.GCDViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule =
    module {
        viewModelOf(::GCDViewModel)
        viewModel<GCDViewModel> { GCDViewModel(get(), get()) }
        factoryOf(::GCDCalculator)
        factoryOf(::GCDState)
    }
