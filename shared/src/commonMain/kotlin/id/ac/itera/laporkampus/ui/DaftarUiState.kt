package id.ac.itera.laporkampus.ui

import org.example.laporkampus.model.Laporan

// Modul 6, Langkah 10: tiga keadaan layar daftar ditulis sebagai sealed interface.
// Bandingkan dengan tiga Boolean terpisah: di sini keadaan mustahil (misalnya
// memuat sekaligus gagal) tidak bisa ditulis sama sekali, dan when di layar
// diperiksa lengkap oleh compiler.
sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Berhasil(val laporan: List<Laporan>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}
