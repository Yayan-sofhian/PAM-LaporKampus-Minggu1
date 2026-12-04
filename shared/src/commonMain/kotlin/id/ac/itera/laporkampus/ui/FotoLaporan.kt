package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.example.laporkampus.model.Laporan

// Kotak pengganti foto. Untuk sementara hanya berisi teks.
@Composable
fun FotoAtauKosong(url: String?) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF1EDE1)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (url == null) "Belum ada foto" else "Foto tersedia",
            color = Color.Gray
        )
    }
}

// Box menumpuk: label status ditaruh di pojok kanan atas kotak foto.
// tukarUrutan = true dipakai untuk membuktikan bahwa anak yang ditulis
// belakangan digambar paling atas (menutupi anak sebelumnya).
@Composable
fun FotoLaporan(laporan: Laporan, tukarUrutan: Boolean = false) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp),
        contentAlignment = Alignment.TopEnd
    ) {
        if (tukarUrutan) {
            LabelStatus(laporan.status)
            FotoAtauKosong(laporan.foto)
        } else {
            FotoAtauKosong(laporan.foto)
            LabelStatus(laporan.status)
        }
    }
}