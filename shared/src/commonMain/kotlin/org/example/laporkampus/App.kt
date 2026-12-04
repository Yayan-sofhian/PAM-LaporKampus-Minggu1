
package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.laporkampus.SumberLaporanPalsu
import org.example.laporkampus.latihanAsyncAwait
import org.example.laporkampus.ukurWaktu
import org.example.laporkampus.ukurAsyncAwait
import org.example.laporkampus.ujiCollectDuaKali
import org.example.laporkampus.ujiFilterMap
import org.example.laporkampus.model.Laporan
import org.example.laporkampus.model.StatusLaporan
import org.example.laporkampus.model.label
import org.example.laporkampus.latihanOperatorFlow
import org.example.laporkampus.latihanStateFlow

@Composable
fun App() {
    LaunchedEffect(Unit) {
        ukurWaktu()
        ukurAsyncAwait()

        println("=== HANDS-ON 1: ASYNC/AWAIT ===")
        latihanAsyncAwait()

        println("=== HANDS-ON 2: OPERATOR FLOW ===")
        latihanOperatorFlow()

        println("=== HANDS-ON 3: STATEFLOW ===")
        latihanStateFlow()

        ujiCollectDuaKali()
        ujiFilterMap()

        println("=== UJI PANTAU LAPORAN ===")

        val laporanContoh = Laporan(
            id = 1,
            judul = "Proyektor mati",
            deskripsi = "Proyektor tidak menyala",
            lokasi = "GKU 1 R201",
            foto = null,
            status = StatusLaporan.MENUNGGU
        )

        SumberLaporanPalsu.pantau(laporanContoh).collect { laporan ->
            println("Status laporan: ${laporan.status.label()}")
        }
    }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Halo, Yayan Sofhian!",
                    style = MaterialTheme.typography.headlineMedium
                )

                Text(
                    text = "NIM: 124140203",
                    modifier = Modifier.padding(top = 8.dp),
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = "Selamat datang di LaporKampus",
                    modifier = Modifier.padding(top = 16.dp),
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = "Platform: ${getPlatform().name}",
                    modifier = Modifier.padding(top = 8.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}