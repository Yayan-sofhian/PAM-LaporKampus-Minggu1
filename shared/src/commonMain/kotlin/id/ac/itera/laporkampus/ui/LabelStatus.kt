package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.laporkampus.model.StatusLaporan
import org.example.laporkampus.model.label

// Label status laporan, gayanya mengikuti Modul 03 (bentuk pil, warna lembut).
// Disesuaikan dengan 4 varian StatusLaporan milik project ini.
//
// Catatan Modul 6: status "Ditolak" membawa alasan yang bisa panjang, jadi
// teks dibatasi dua baris dengan ellipsis supaya label tidak mendorong judul
// laporan keluar layar saat datanya datang dari server.
@Composable
fun LabelStatus(status: StatusLaporan, modifier: Modifier = Modifier) {

    val (teks, warna) = when (status) {
        StatusLaporan.MENUNGGU -> status.label() to Color(0xFFF6EDCF)      // kuning lembut
        StatusLaporan.DIPROSES -> status.label() to Color(0xFFE6E2D6)      // beige
        StatusLaporan.SELESAI -> status.label() to Color(0xFFDCEFD6)       // hijau lembut
        is StatusLaporan.Ditolak -> status.label() to Color(0xFFF6D6D6)    // merah lembut
    }

    Text(
        text = teks,
        fontSize = 12.sp,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
        color = Color(0xFF3C3C3C), // teks gelap supaya terbaca di latar pastel
        modifier = modifier
            .background(warna, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}