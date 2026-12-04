package id.ac.itera.laporkampus.ui

// Modul 04, Langkah 8: satu data class untuk seluruh layar form.
// Semua yang dibutuhkan layar ada di satu tempat, dan setiap nilai punya bawaan.
// pesan bertipe nullable karena pesan baru ada setelah laporan terkirim.
data class FormLaporanUiState(
    val judul: String = "",
    val deskripsi: String = "",
    val lokasi: String = "",
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    // Properti yang dihitung (bukan disimpan). Nilainya selalu ikut nilai lain,
    // jadi mustahil tombol Kirim aktif padahal judul/lokasi masih kosong.
    val bisaKirim: Boolean
        get() = judul.isNotBlank() && lokasi.isNotBlank() && !sedangMengirim
}
