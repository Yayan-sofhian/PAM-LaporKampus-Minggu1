package org.example.laporkampus

// Versi sendiri dari fungsi ulangi (Modul 03 hal. 14).
// Menerima lambda (Int) -> Unit, yaitu aksi yang dijalankan berulang
// dan tiap panggilan dikasih nomor urut mulai dari 1.
fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    var i = 1
    while (i <= kali) {
        aksi(i)
        i++
    }
}