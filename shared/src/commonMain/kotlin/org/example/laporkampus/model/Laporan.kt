package org.example.laporkampus.model

data class Laporan(
    val id: Int,
    val judul: String,
    val deskripsi: String,
    val lokasi: String,
    val foto: String?,
    val status: StatusLaporan
)

sealed class StatusLaporan {
    object MENUNGGU : StatusLaporan()
    object DIPROSES : StatusLaporan()
    object SELESAI : StatusLaporan()

    data class Ditolak(val alasan: String) : StatusLaporan()
}

fun StatusLaporan.label(): String {
    return when (this) {
        StatusLaporan.MENUNGGU -> "Menunggu"
        StatusLaporan.DIPROSES -> "Diproses"
        StatusLaporan.SELESAI -> "Selesai"
        is StatusLaporan.Ditolak -> "Ditolak: ${this.alasan}"
    }
}

fun Laporan.ringkas(): String {
    return "$judul - ${status.label()}"
}

fun Laporan.adaFoto(): Boolean {
    return !foto.isNullOrBlank()
}