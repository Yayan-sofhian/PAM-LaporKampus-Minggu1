package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// =====================================================================
// EKSPERIMEN STATE - Modul 04 Langkah 1 sampai 4
// File ini SEMENTARA dipakai untuk membuktikan gejalanya sendiri di
// Android Studio (Bagian 1). Bukan bagian aplikasi akhir.
// =====================================================================

// Langkah 1: variabel biasa. kerangka sama seperti modul, ditambah
// println(it) untuk membuktikan nilainya sebenarnya berubah.
@Composable
fun FormLaporanVariabelBiasa() {
    var judul = "" // variabel biasa, bukan state

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextField(
            value = judul,
            onValueChange = {
                judul = it
                println(it) // Modul 04 Langkah 1: buktikan keluarannya di Logcat
            },
            label = { Text("Judul") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// Langkah 2 (versi "hapus remember"): mutableStateOf saja, tanpa remember.
// Compose tetap diberi tahu, tetapi objek state-nya dibuat ulang tiap kali
// composable dipanggil, jadi isinya kembali kosong.
@Composable
fun FormLaporanTanpaRemember() {
    var judul by mutableStateOf("")

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul (mutableStateOf saja)") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// Langkah 2: remember + mutableStateOf. Huruf muncul dan penghitung ikut berubah.
@Composable
fun FormLaporanRemember() {
    var judul by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul (remember)") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// Langkah 4: rememberSaveable. Nilainya tetap walau layar diputar.
@Composable
fun FormLaporanSaveable() {
    var judul by rememberSaveable { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul (rememberSaveable)") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// Ketiga versi ditampilkan sekaligus. Isi kolom 2 dan 3 dengan teks yang sama
// ("AC mati"), lalu putar emulator: kolom "remember" hilang, "rememberSaveable"
// tetap. Kolom 1 tidak akan terisi karena memang variabel biasa.
@Composable
fun LayarEksperimenState() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Eksperimen State (Modul 04)",
            style = MaterialTheme.typography.headlineSmall
        )

        Text("1) Variabel biasa — rusak", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        FormLaporanVariabelBiasa()

        Text("2) mutableStateOf tanpa remember — kosong lagi", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        FormLaporanTanpaRemember()

        Text("3) remember — hilang saat diputar", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        FormLaporanRemember()

        Text("4) rememberSaveable — tetap saat diputar", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        FormLaporanSaveable()
    }
}
