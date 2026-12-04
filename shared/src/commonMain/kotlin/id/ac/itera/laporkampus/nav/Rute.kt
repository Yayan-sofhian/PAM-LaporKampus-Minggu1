package id.ac.itera.laporkampus.nav

import kotlinx.serialization.Serializable

// Modul 05, Langkah 2: rute bertipe.
// Rute tanpa data ditulis sebagai object. Rute yang membawa data memakai
// data class, sehingga tipe argumennya diperiksa compiler.
// Anotasi @Serializable dibutuhkan supaya rute bisa disimpan pustaka navigasi.
@Serializable object RuteBeranda
@Serializable data class RuteDetail(val id: Int)
@Serializable object RuteForm
@Serializable object RuteAsisten
@Serializable object RuteProfil
