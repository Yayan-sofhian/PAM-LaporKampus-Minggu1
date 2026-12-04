package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.laporkampus.model.Laporan
import org.example.laporkampus.model.StatusLaporan

// Layar utama: judul + daftar laporan + FAB "Buat laporan".
// Mengikuti Modul 03 hal. 18.
@Composable
fun LayarUtama(
    semua: List<Laporan>,
    onBuatLaporan: () -> Unit = {},
    bukaDetail: (Int) -> Unit = {}
) {

    // Hanya laporan yang belum selesai, lalu diurutkan dari yang terbaru (id terbesar).
    val tampil = semua
        .filter { it.status != StatusLaporan.SELESAI }
        .sortedByDescending { it.id }

    Scaffold(
        floatingActionButton = {
            // Catatan: Icons.Default.Add butuh library material-icons yang sudah tidak
            // dipublikasikan untuk Compose versi ini, jadi dipakai teks "+".
            FloatingActionButton(
                onClick = onBuatLaporan,
                modifier = Modifier.semantics { contentDescription = "Buat laporan" }
            ) {
                Text(text = "+", fontSize = 24.sp)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Text(
                text = "LaporKampus",
                fontSize = 28.sp,
                modifier = Modifier.padding(16.dp)
            )

            DaftarLaporan(
                semua = tampil,
                onPilih = { laporan -> bukaDetail(laporan.id) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}