package org.example.laporkampus.data

import kotlinx.serialization.Serializable
import org.example.laporkampus.model.Laporan
import org.example.laporkampus.model.StatusLaporan

// Modul 6, Langkah 4: DTO (data transfer object) = bentuk data persis seperti
// yang dikirim server (JSON). Nama properti HARUS sama dengan kunci JSON.
// Properti dengan nilai bawaan = null boleh tidak dikirim server.
@Serializable
data class LaporanDto(
    val id: Int,
    val judul: String,
    val deskripsi: String = "",
    val lokasi: String,
    val status: String = "Menunggu",
    val petugas: String? = null,
    val catatan: String? = null
)

// Dipakai saat mengirim laporan baru. id dibuat server, jadi tidak dikirim.
@Serializable
data class LaporanBaruDto(
    val judul: String,
    val deskripsi: String = "",
    val lokasi: String
)

// Modul 6, Langkah 9: penerjemah DTO (bentuk server) menjadi Laporan (bentuk
// aplikasi). Status di server berupa teks, sedangkan aplikasi memakai sealed
// class StatusLaporan. Cabang else menangani status yang belum dikenal supaya
// aplikasi tidak crash kalau server menambah status baru.
fun LaporanDto.keLaporan() = Laporan(
    id = id,
    judul = judul,
    deskripsi = deskripsi,
    lokasi = lokasi,
    foto = null, // foto baru ditangani di Modul 8
    status = when (status.trim().lowercase()) {
        "diproses" -> StatusLaporan.DIPROSES
        "selesai" -> StatusLaporan.SELESAI
        "ditolak" -> StatusLaporan.Ditolak(catatan.orEmpty())
        else -> StatusLaporan.MENUNGGU
    }
)
