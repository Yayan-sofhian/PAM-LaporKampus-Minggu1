package org.example.laporkampus.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import id.ac.itera.laporkampus.db.LaporanEntity
import id.ac.itera.laporkampus.db.LaporKampusDb
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import org.example.laporkampus.model.Laporan
import org.example.laporkampus.model.StatusLaporan

// Modul 7, Langkah 7/9: mengubah baris database menjadi Laporan milik aplikasi,
// sama seperti versi DTO di Modul 6. id diubah dari Long ke Int, status teks
// diterjemahkan ke sealed class StatusLaporan.
fun LaporanEntity.keLaporan(): Laporan = Laporan(
    id = id.toInt(),
    judul = judul,
    deskripsi = deskripsi,
    lokasi = lokasi,
    foto = foto,
    status = when (status.trim().lowercase()) {
        "diproses" -> StatusLaporan.DIPROSES
        "selesai" -> StatusLaporan.SELESAI
        "ditolak" -> StatusLaporan.Ditolak(catatan.orEmpty())
        else -> StatusLaporan.MENUNGGU
    }
)

// Modul 7, Langkah 9: offline-first. Layar membaca database, dan jaringan
// hanya bertugas menyegarkan isi database. Database menjadi satu sumber
// kebenaran, sehingga data terakhir tetap tampil walau sedang offline.
class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val api: LaporanApi
) : Sumber<Laporan> {

    // Layar mengamati database. Setiap kali tabel berubah (oleh segarkan atau
    // tombol lain), Flow memancarkan daftar terbaru tanpa perlu dipanggil ulang.
    fun pantauSemua(): Flow<List<Laporan>> =
        db.laporanQueries.semua()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { daftar -> daftar.map { it.keLaporan() } }

    // Ambil dari server DULU, baru tulis ke database di dalam satu transaksi.
    // Kalau api.semua() gagal, exception keluar sebelum database disentuh,
    // sehingga data lama tetap aman saat offline.
    suspend fun segarkan() {
        val dariServer = api.semua()
        db.transaction {
            db.laporanQueries.hapusSemua()
            dariServer.forEach { dto ->
                db.laporanQueries.simpan(
                    dto.id.toLong(),
                    dto.judul,
                    dto.deskripsi,
                    dto.lokasi,
                    dto.status,
                    dto.catatan,
                    null
                )
            }
        }
    }

    override suspend fun semua(): List<Laporan> =
        db.laporanQueries.semua().executeAsList().map { it.keLaporan() }

    override suspend fun ambil(id: Int): Laporan =
        db.laporanQueries.byId(id.toLong()).executeAsOneOrNull()?.keLaporan()
            ?: throw NoSuchElementException("Laporan $id tidak ditemukan")

    override fun pantau(id: Int): Flow<Laporan> = flow { emit(ambil(id)) }

    // Form tetap mengirim ke server (Modul 6), lalu database disegarkan supaya
    // daftar ikut memperlihatkan laporan baru.
    override suspend fun kirim(baru: Laporan): Laporan {
        val hasil = api.kirim(LaporanBaruDto(baru.judul, baru.deskripsi, baru.lokasi)).keLaporan()
        segarkan()
        return hasil
    }
}
