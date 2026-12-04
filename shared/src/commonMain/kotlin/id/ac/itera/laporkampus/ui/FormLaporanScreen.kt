package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

// Modul 04, Langkah 10: layar yang membaca ViewModel.
// Layar ini hanya menampilkan uiState dan meneruskan aksi pengguna.
// KolomTeks yang sama dipakai untuk judul, deskripsi, dan lokasi tanpa diubah.
@Composable
fun FormLaporanScreen(
    onLihatDaftar: () -> Unit = {},
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() }
) {
    val state by vm.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onLihatDaftar) {
            Text("Lihat daftar")
        }

        Text(
            text = "Buat Laporan",
            style = MaterialTheme.typography.headlineSmall
        )

        KolomTeks("Judul", state.judul, vm::ubahJudul)
        state.pesanGalat?.let { galat ->
            Text(
                text = galat,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
        KolomTeks(
            "Deskripsi",
            state.deskripsi,
            vm::ubahDeskripsi,
            singleLine = false
        )
        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)

        Button(
            onClick = vm::kirim,
            enabled = state.bisaKirim
        ) {
            Text(if (state.sedangMengirim) "Mengirim" else "Kirim")
        }

        state.pesan?.let { pesan ->
            Text(
                text = pesan,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
