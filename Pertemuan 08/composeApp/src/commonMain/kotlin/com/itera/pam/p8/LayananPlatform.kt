package com.itera.pam.p8

interface Pemberitahu {
    fun tampilkan(pesan: String)
}

class PemberitahuPalsu : Pemberitahu {
    val pesanTerkirim = mutableListOf<String>()
    override fun tampilkan(pesan: String) {
        pesanTerkirim.add(pesan)
    }
}

interface PenggetarPerangkat {
    fun getar()
}

class PenggetarPalsu : PenggetarPerangkat {
    var jumlahGetar: Int = 0
        private set
    override fun getar() {
        jumlahGetar++
    }
}
