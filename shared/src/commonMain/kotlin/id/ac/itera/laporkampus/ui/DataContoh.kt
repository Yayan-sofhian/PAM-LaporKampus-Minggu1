package id.ac.itera.laporkampus.ui

import org.example.laporkampus.model.Laporan
import org.example.laporkampus.model.StatusLaporan

// Data contoh (minimal sepuluh) untuk mengisi daftar di Pertemuan 3.
// Nanti bisa diganti dengan data asli dari SumberLaporanPalsu / server.
val contohLaporan: List<Laporan> = listOf(
    Laporan(1, "Proyektor mati", "Proyektor tidak menyala", "GKU 1 R201", null, StatusLaporan.MENUNGGU),
    Laporan(2, "AC tidak dingin", "AC menyala tapi tidak dingin", "GKU 2 R305", null, StatusLaporan.DIPROSES),
    Laporan(3, "Keran bocor", "Air terus menetes", "Perpustakaan", null, StatusLaporan.SELESAI),
    Laporan(4, "Lampu kelas putus", "Lampu depan mati", "Lab R202", null, StatusLaporan.MENUNGGU),
    Laporan(5, "Kursi rusak", "Sandaran kursi patah", "GKU 1 R105", null, StatusLaporan.DIPROSES),
    Laporan(6, "Proyektor buram", "Lensa proyektor kotor", "GKU 2 R301", null, StatusLaporan.SELESAI),
    Laporan(7, "Wifi lambat", "Koneksi sering terputus", "Gedung A Lobi", null, StatusLaporan.MENUNGGU),
    Laporan(8, "Papan tulis kotor", "Sulit dibersihkan", "GKU 1 R301", null, StatusLaporan.SELESAI),
    Laporan(9, "Pintu kelas macet", "Susah ditutup", "Lab R103", null, StatusLaporan.DIPROSES),
    Laporan(10, "Stop kontak rusak", "Tidak mengalirkan listrik", "GKU 2 R201", null, StatusLaporan.MENUNGGU),
    Laporan(11, "Kursi goyang", "Kaki kursi tidak seimbang", "GKU 1 R110", null, StatusLaporan.DIPROSES),
    Laporan(12, "Kipas angin berisik", "Suara berisik saat dinyalakan", "GKU 2 R210", null, StatusLaporan.Ditolak("Bukan kerusakan, hanya kotor"))
)