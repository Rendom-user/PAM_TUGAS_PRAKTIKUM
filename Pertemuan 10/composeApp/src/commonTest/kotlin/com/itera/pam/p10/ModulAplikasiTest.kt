package com.itera.pam.p10

import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import kotlin.test.Test
import kotlin.test.assertNotNull

class ModulAplikasiTest {
    @Test fun modulUjiMenyediakanAsistenPalsuDanDapatDihentikan() {
        val app = startKoin { modules(dataModule, uiModule) }
        try {
            assertNotNull(app.koin.get<AsistenLaporan>())
            assertNotNull(app.koin.get<AsistenViewModel>())
        } finally {
            stopKoin()
        }
    }
}
