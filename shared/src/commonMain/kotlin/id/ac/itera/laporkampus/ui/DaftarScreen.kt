package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Modul 6, Langkah 10: layar memilih tampilan berdasarkan keadaan (when).
// when (val s = state) membuat smart cast bekerja, sehingga s.laporan dan
// s.pesan bisa dibaca langsung. LayarDaftar/LayarUtama dari Modul 5 sekarang
// menerima daftar sebagai parameter (tidak lagi membaca penyimpanan sendiri).
@Composable
fun DaftarScreen(
    vm: DaftarViewModel,
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit
) {
    val state by vm.uiState.collectAsState()

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when (val s = state) {
            DaftarUiState.Memuat ->
                CircularProgressIndicator()

            is DaftarUiState.Berhasil ->
                LayarUtama(
                    semua = s.laporan,
                    onBuatLaporan = bukaForm,
                    bukaDetail = bukaDetail
                )

            is DaftarUiState.Gagal ->
                PesanGagal(s.pesan, vm::muat)
        }
    }
}

// Pesan gagal yang jelas + tombol "Coba lagi" yang memanggil ulang muat().
@Composable
fun PesanGagal(pesan: String, onCobaLagi: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(pesan)
        Button(onClick = onCobaLagi) { Text("Coba lagi") }
    }
}
