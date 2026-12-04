package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.laporkampus.model.Laporan
import org.example.laporkampus.model.StatusLaporan

// 200 laporan contoh, dibuat otomatis supaya daftarnya panjang.
val duaRatusLaporan: List<Laporan> = (1..200).map { i ->
    Laporan(
        id = i,
        judul = "Laporan #$i",
        deskripsi = "Deskripsi laporan ke-$i",
        lokasi = "Ruang ${i % 20 + 1}",
        foto = null,
        status = when (i % 3) {
            0 -> StatusLaporan.SELESAI
            1 -> StatusLaporan.MENUNGGU
            else -> StatusLaporan.DIPROSES
        }
    )
}

// Cara 1: Column + forEach. Semua 200 kartu dibuat sekaligus,
// jadi wajib dibungkus verticalScroll supaya bisa digulir.
@Composable
fun DaftarPakaiColumn(semua: List<Laporan>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        semua.forEach { laporan ->
            KartuLaporan(laporan)
        }
    }
}

// Cara 2: LazyColumn. Hanya item yang terlihat yang dibuat.
@Composable
fun DaftarPakaiLazyColumn(semua: List<Laporan>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(semua, key = { it.id }) { laporan ->
            KartuLaporan(laporan)
        }
    }
}