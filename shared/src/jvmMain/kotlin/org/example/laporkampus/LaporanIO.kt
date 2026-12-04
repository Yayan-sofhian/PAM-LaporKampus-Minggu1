package org.example.laporkampus

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.example.laporkampus.model.Laporan

suspend fun muatDetail(id: Int): Laporan {
    return withContext(Dispatchers.IO) {
        ambilLaporan(id)
    }
}