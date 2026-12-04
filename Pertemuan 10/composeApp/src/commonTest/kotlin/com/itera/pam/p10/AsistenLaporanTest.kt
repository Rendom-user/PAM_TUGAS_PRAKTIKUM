package com.itera.pam.p10

import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AsistenLaporanTest {
    @Test fun asistenPalsuMemberiSaran() = runTest {
        val hasil = AsistenPalsu().beriSaran("Lampu koridor padam")
        assertTrue(hasil.isSuccess)
        assertEquals("Fasilitas", hasil.getOrThrow().kategori)
    }

    @Test fun asistenGagalMengembalikanFailure() = runTest {
        val hasil = AsistenGagal().beriSaran("Lampu koridor padam")
        assertTrue(hasil.isFailure)
    }

    @Test fun saranMemilikiLangkahDanPertanyaan() = runTest {
        val saran = AsistenPalsu().beriSaran("Lampu padam").getOrThrow()
        assertTrue(saran.langkahAwal.isNotEmpty())
        assertTrue(saran.pertanyaanLanjutan.isNotEmpty())
    }
}
