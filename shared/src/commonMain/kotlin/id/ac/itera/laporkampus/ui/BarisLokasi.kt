package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Baris lokasi + waktu, latihan memakai weight di dalam Row.
// Sesuai soal: lokasi diberi weight(2f) dan waktu diberi weight(1f).
@Composable
fun BarisLokasi(lokasi: String, waktu: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Pengganti Icons.Default.Place, karena library material-icons tidak tersedia.
        Box(
            modifier = Modifier
                .padding(end = 8.dp)
                .size(10.dp)
                .background(Color(0xFFE57373), CircleShape)
        )

        Text(
            text = lokasi,
            modifier = Modifier.weight(2f)
        )
        Text(
            text = waktu,
            color = Color.Gray,
            modifier = Modifier.weight(1f)
        )
    }
}