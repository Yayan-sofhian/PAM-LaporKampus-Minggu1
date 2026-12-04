package id.ac.itera.laporkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.LayarEksperimenState
import id.ac.itera.laporkampus.ui.LayarUtama
import org.example.laporkampus.data.PenyimpananLaporan

// SEMENTARA (eksperimen Bagian 1, Modul 04 Langkah 1-4):
// true  -> menampilkan layar eksperimen state
// false -> kembali ke aplikasi asli (form + daftar)
private const val TAMPILKAN_EKSPERIMEN = false

// Modul 04: layar daftar dan layar form membaca sumber data yang sama,
// yaitu PenyimpananLaporan. Perpindahan layar dengan if ini hanya sementara
// dan akan diganti navigasi sungguhan di Modul 5.
@Composable
fun App() {
    MaterialTheme {
        if (TAMPILKAN_EKSPERIMEN) {
            LayarEksperimenState()
        } else {
            var diForm by remember { mutableStateOf(false) }
            val daftar by PenyimpananLaporan.daftar.collectAsState()

            if (diForm) {
                FormLaporanScreen(onLihatDaftar = { diForm = false })
            } else {
                LayarUtama(semua = daftar, onBuatLaporan = { diForm = true })
            }
        }
    }
}
