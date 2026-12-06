package org.example.laporkampus

import id.ac.itera.laporkampus.ui.contohLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import org.example.laporkampus.data.Sumber
import org.example.laporkampus.model.Laporan

// Modul 6, Langkah 9: sumber palsu (dari Modul 2) kini mengimplementasikan
// interface Sumber yang sudah diperluas. Berguna saat server belum siap atau
// untuk pengujian di Modul 10. Delay 500 ms meniru jaringan, jadi keadaan
// "Memuat" tetap terlihat walau tidak memanggil server.
class SumberLaporanPalsu : Sumber<Laporan> {

    private val daftar = MutableStateFlow(contohLaporan)

    override suspend fun semua(): List<Laporan> {
        delay(500)
        return daftar.value
    }

    override suspend fun ambil(id: Int): Laporan =
        daftar.value.first { it.id == id }

    override fun pantau(id: Int): Flow<Laporan> =
        daftar.map { semua -> semua.first { it.id == id } }

    override suspend fun kirim(baru: Laporan): Laporan {
        val idBaru = (daftar.value.maxOfOrNull { it.id } ?: 0) + 1
        val tersimpan = baru.copy(id = idBaru)
        daftar.update { it + tersimpan }
        return tersimpan
    }
}
