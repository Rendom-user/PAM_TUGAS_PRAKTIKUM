package com.itera.pam.p5

import kotlinx.serialization.Serializable

sealed interface Rute {
    @Serializable data object Daftar : Rute
    @Serializable data class Detail(val id: Int) : Rute
    @Serializable data object Form : Rute
    @Serializable data object Profil : Rute
    @Serializable data object Bantuan : Rute
}