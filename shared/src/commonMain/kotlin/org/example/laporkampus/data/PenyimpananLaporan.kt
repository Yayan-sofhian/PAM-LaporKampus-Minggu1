package org.example.laporkampus.data

import id.ac.itera.laporkampus.ui.contohLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.example.laporkampus.model.Laporan
import org.example.laporkampus.model.StatusLaporan

// Modul 04, bagian "Menyambungkan form dengan layar daftar".
// Tempat penyimpanan sementara: daftar laporan disimpan dalam MutableStateFlow
// supaya dibaca oleh layar form dan layar daftar sekaligus.
//
// _daftar private (hanya penyimpanan yang boleh mengubah), daftar publik
// dan hanya bisa dibaca. Sama seperti saldo bank di analogi modul.
object PenyimpananLaporan {

    private val _daftar = MutableStateFlow(contohLaporan) // 12 laporan dari Modul 3
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    // Laporan baru masuk sebagai salinan baru (lama + ...), bukan mengubah
    // daftar yang lama. Statusnya MENUNGGU, id-nya lanjut dari yang terbesar.
    fun tambah(judul: String, deskripsi: String, lokasi: String) = _daftar.update { lama ->
        val idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
        lama + Laporan(
            id = idBaru,
            judul = judul,
            deskripsi = deskripsi,
            lokasi = lokasi,
            foto = null,
            status = StatusLaporan.MENUNGGU
        )
    }
}
