package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.laporkampus.model.label

// Modul 05, Langkah 7: menampilkan ketiga keadaan detail.
// LabelStatus (Modul 3) dan label() (Modul 2) dipakai lagi tanpa diubah.
@Composable
fun LayarDetail(state: DetailUiState, kembali: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(onClick = kembali) { Text("Kembali") }

        when (state) {
            DetailUiState.Memuat -> CircularProgressIndicator()
            DetailUiState.TidakDitemukan -> Text("Laporan tidak ditemukan")
            is DetailUiState.Ada -> {
                Text(state.laporan.judul, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text(state.laporan.lokasi, color = Color.Gray)
                LabelStatus(state.laporan.status)
                Text(state.laporan.status.label())
                Text(state.laporan.deskripsi)
            }
        }
    }
}

// Layar sementara untuk rute Asisten dan Profil. Isinya boleh teks dulu,
// yang penting sambungan navigasinya ada (Langkah 10 / bagian "Bawa ke proyekmu").
@Composable
fun LayarSementara(judul: String, kembali: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(onClick = kembali) { Text("Kembali") }
        Text(judul, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Layar ini masih berupa teks sementara.")
    }
}
