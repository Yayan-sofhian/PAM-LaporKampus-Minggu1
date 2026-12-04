package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.example.laporkampus.model.Laporan

// LayarDaftar versi latihan (Modul 03 hal. 7).
// Parameter arrangement sengaja dibuka supaya bisa dicoba:
//   Arrangement.spacedBy(12.dp)  -> jarak tetap 12 dp antar anak
//   Arrangement.SpaceBetween     -> anak pertama di atas, terakhir di bawah
//   Arrangement.Center           -> semua anak berkumpul di tengah
@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    arrangement: Arrangement.Vertical
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = arrangement
    ) {
        Text("LaporKampus")
        Text("${semua.size} laporan aktif", color = Color.Gray)
        semua.take(3).forEach { Text(it.judul) }
    }
}

// Latihan pemakaian KartuLaporan dengan tiga cara (Modul 03 hal. 14).
@Composable
fun DemoKartuLaporan(laporan: Laporan) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // 1) pakai parameter bawaan semua
        KartuLaporan(laporan)

        // 2) versi ringkas: lokasi disembunyikan
        KartuLaporan(laporan, ringkas = true)

        // 3) kasih aksi klik sendiri
        KartuLaporan(laporan, onKlik = { /* nanti buka detail di Modul 5 */ })
    }
}

// Latihan urutan Modifier (Modul 03 hal. 10-11).
// padding(16.dp) -> jarak di luar warna
// background(...) -> warna latar
// padding(8.dp)  -> jarak di dalam warna
@Composable
fun DemoPadding() {
    Text(
        text = "Diproses",
        modifier = Modifier
            .padding(16.dp)
            .background(Color(0xFFF6EDCF))
            .padding(8.dp)
    )
}