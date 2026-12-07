package id.ac.itera.laporkampus.ui

// Modul 04, Langkah 8: satu data class untuk seluruh layar form.
// Semua yang dibutuhkan layar ada di satu tempat, dan setiap nilai punya bawaan.
// pesan bertipe nullable karena pesan baru ada setelah laporan terkirim.
data class FormLaporanUiState(
    val judul: String = "",
    val deskripsi: String = "",
    val lokasi: String = "",
    val sedangMengirim: Boolean = false,
    val pesan: String? = null,
    // Modul 6: terkirim khusus menandai keberhasilan. pesan dipakai untuk
    // keberhasilan DAN kegagalan, jadi tidak bisa lagi dijadikan pemicu
    // kembali ke daftar (kalau gagal, kita tetap di form).
    val terkirim: Boolean = false,
    // Modul 8: foto bukti laporan
    val foto: ByteArray? = null
) {
    // Aturan bisnis Bagian 3 No.2: judul minimal 3 huruf (spasi tepi diabaikan).
    val judulValid: Boolean
        get() = judul.trim().length >= 3

    // Properti yang dihitung (bukan disimpan). Nilainya selalu ikut nilai lain,
    // jadi mustahil tombol Kirim aktif padahal judul belum valid atau lokasi kosong.
    val bisaKirim: Boolean
        get() = judulValid && lokasi.isNotBlank() && !sedangMengirim

    // Pesan galat muncul saat judul sudah mulai diisi tetapi belum memenuhi 3 huruf.
    val pesanGalat: String?
        get() = if (judul.isNotBlank() && !judulValid) "Judul minimal 3 huruf" else null
}
