package com.itera.pam.p10

/** Aturan sederhana agar laporan memiliki judul yang layak ditinjau. */
fun bisaKirim(judul: String): Boolean = judul.trim().length >= 3
