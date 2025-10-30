package com.dbordet.gcd.di

import com.dbordet.gcd.domain.GCDCalculator
import com.dbordet.gcd.ui.gcd.GCDViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule =
    module {
        viewModelOf(::GCDViewModel)
        factoryOf(::GCDCalculator)
    }
