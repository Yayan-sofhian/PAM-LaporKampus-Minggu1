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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.platform.rememberAmbilFoto

// Modul 04, Langkah 10: layar yang membaca ViewModel.
// Layar ini hanya menampilkan uiState dan meneruskan aksi pengguna.
// KolomTeks yang sama dipakai untuk judul, deskripsi, dan lokasi tanpa diubah.
//
// Modul 05, Langkah 3: ditambah parameter selesai. Setelah laporan terkirim,
// layar otomatis kembali ke daftar tanpa perlu menekan tombol apa pun.
//
// Modul 06: ViewModel kini menerima sumber (server), jadi dibuat di App lalu
// dikirim ke layar lewat parameter vm. Karena itu parameter default dihapus.
@Composable
fun FormLaporanScreen(
    selesai: () -> Unit,
    vm: FormLaporanViewModel
) {
    val state by vm.uiState.collectAsState()

    // Modul 06: pemicu kembali ke daftar adalah terkirim, BUKAN pesan. Pesan
    // sekarang juga diisi saat gagal, jadi memakai pesan sebagai pemicu akan
    // membuat form ikut menutup padahal laporan gagal terkirim.
    LaunchedEffect(state.terkirim) {
        if (state.terkirim) selesai()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = selesai) {
            Text("Kembali")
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

        val ambilFoto = rememberAmbilFoto { vm.lampirkanFoto(it) }
        Button(onClick = ambilFoto) {
            Text("Ambil foto bukti")
        }
        state.foto?.let {
            Text("Foto terlampir, ${it.size / 1024} KB")
        }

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
