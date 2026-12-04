package org.example.laporkampus.model

data class RiwayatLaporan(
    val id: Int,
    val laporanId: Int,
    val statusSebelumnya: StatusLaporan?,
    val statusSekarang: StatusLaporan,
    val waktu: String
)