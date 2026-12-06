package org.example.laporkampus.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.example.laporkampus.model.Laporan

// Modul 6, Langkah 9: implementasi Sumber yang mengambil data dari server.
// LaporanApi hanya berurusan dengan HTTP; kelas ini menerjemahkan hasilnya
// menjadi Laporan milik aplikasi lewat extension keLaporan().
class SumberLaporanJaringan(private val api: LaporanApi) : Sumber<Laporan> {

    override suspend fun semua(): List<Laporan> =
        api.semua().map { it.keLaporan() }

    override suspend fun ambil(id: Int): Laporan =
        api.ambil(id).keLaporan()

    override fun pantau(id: Int): Flow<Laporan> = flow { emit(ambil(id)) }

    override suspend fun kirim(baru: Laporan): Laporan =
        api.kirim(LaporanBaruDto(baru.judul, baru.deskripsi, baru.lokasi)).keLaporan()
}
