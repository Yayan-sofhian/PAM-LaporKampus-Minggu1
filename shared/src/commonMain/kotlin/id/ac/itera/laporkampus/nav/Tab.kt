package id.ac.itera.laporkampus.nav

// Modul 05, Langkah 9: daftar tab menu bawah.
// Tiga tujuan utama: Beranda, Asisten, dan Profil.
// Catatan: ikon diganti teks (emoji) karena library material-icons tidak
// tersedia untuk versi Compose project ini (sama seperti FAB "+" di Modul 3).
data class Tab(val label: String, val ikon: String, val rute: Any)

val TAB: List<Tab> = listOf(
    Tab("Beranda", "\uD83C\uDFE0", RuteBeranda),
    Tab("Asisten", "\uD83E\uDD16", RuteAsisten),
    Tab("Profil", "\uD83D\uDC64", RuteProfil)
)
