package com.itera.pam.p10

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BisaKirimTest {
    @Test fun judulValidDapatDikirim() { // Arrange
        val judul = "AC"
        // Act: aturan minimal tiga karakter setelah trim
        assertFalse(bisaKirim(judul)) // Assert
    }

    @Test fun judulTigaKarakterDapatDikirim() {
        val judul = "ACM"
        assertTrue(bisaKirim(judul))
    }

    @Test fun judulKosongDitolak() {
        assertFalse(bisaKirim(""))
    }

    @Test fun spasiDiSekitarJudulDiabaikan() {
        assertTrue(bisaKirim("  Lampu  "))
    }
}
