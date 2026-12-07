package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Modul 7, Langkah 9: layar membaca database lewat ViewModel. Kalau segarkan
// gagal (offline), muncul banner kecil berisi pesan + tombol "Coba lagi",
// sementara daftar terakhir tetap ditampilkan di bawahnya.
@Composable
fun DaftarScreen(
    vm: DaftarViewModel,
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit
) {
    val laporan by vm.laporan.collectAsState()
    val pesan by vm.pesan.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        pesan?.let { teks ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF6EDCF))
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(teks, modifier = Modifier.weight(1f))
                TextButton(onClick = vm::segarkan) { Text("Coba lagi") }
            }
        }

        LayarUtama(
            semua = laporan,
            onBuatLaporan = bukaForm,
            bukaDetail = bukaDetail
        )
    }
}
