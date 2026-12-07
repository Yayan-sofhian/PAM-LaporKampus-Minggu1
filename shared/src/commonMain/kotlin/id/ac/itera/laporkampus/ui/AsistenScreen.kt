package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.ai.SaranLaporan

@Composable
fun KartuSaran(saran: SaranLaporan, onPakai: () -> Unit, onAbaikan: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text("Saran AI", fontWeight = FontWeight.Bold)
            Text("Kategori: ${saran.kategori}")
            Text("Gedung: ${saran.gedung}")
            Text("Urgensi: ${saran.urgensi}")
            if (saran.alasan.isNotBlank()) {
                Text(saran.alasan, fontSize = 12.sp, color = Color.Gray)
            }
            Row(
                modifier = Modifier.padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextButton(onClick = onAbaikan) { Text("Abaikan") }
                Button(onClick = onPakai) { Text("Pakai") }
            }
        }
    }
}

@Composable
fun AsistenScreen(vm: AsistenViewModel) {
    val state by vm.ui.collectAsState()
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Asisten AI LaporKampus", style = MaterialTheme.typography.headlineSmall)

        KolomTeks(
            label = "Deskripsi Kerusakan",
            value = deskripsi,
            onValueChange = { deskripsi = it },
            singleLine = false
        )

        Button(
            onClick = { vm.minta(deskripsi) },
            enabled = deskripsi.isNotBlank() && state !is AsistenUiState.Memuat
        ) {
            Text(if (state is AsistenUiState.Memuat) "Meminta Saran..." else "Minta Saran AI")
        }

        when (val s = state) {
            is AsistenUiState.Memuat -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            }
            is AsistenUiState.Saran -> {
                KartuSaran(
                    saran = s.isi,
                    onPakai = {
                        vm.abaikan()
                    },
                    onAbaikan = { vm.abaikan() }
                )
            }
            is AsistenUiState.Gagal -> {
                Text(s.pesan, color = MaterialTheme.colorScheme.error)
            }
            is AsistenUiState.Kosong -> {}
        }
    }
}
