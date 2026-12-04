package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Satu composable berisi tiga jenis tombol Material 3:
// Button (aksi utama), OutlinedButton (aksi kedua), TextButton (aksi ringan).
@Composable
fun TombolAksi(
    onKirim: () -> Unit = {},
    onSimpanDraf: () -> Unit = {},
    onBatal: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Button(onClick = onKirim) {
            Text("Kirim Laporan")     // aksi utama
        }

        Spacer(modifier = Modifier.width(8.dp))

        OutlinedButton(onClick = onSimpanDraf) {
            Text("Simpan Draf")       // aksi kedua
        }

        Spacer(modifier = Modifier.width(8.dp))

        TextButton(onClick = onBatal) {
            Text("Batal")             // aksi ringan
        }
    }
}
