package com.itera.pam.p10

import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModel

val dataModule: Module = module {
    single<AsistenLaporan> { AsistenPalsu() }
}

val uiModule: Module = module {
    viewModel { AsistenViewModel(get()) }
}
