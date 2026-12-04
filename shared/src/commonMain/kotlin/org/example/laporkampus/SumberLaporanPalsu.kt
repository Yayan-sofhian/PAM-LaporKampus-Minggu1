package org.example.laporkampus

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.example.laporkampus.model.Laporan
import org.example.laporkampus.model.StatusLaporan

object SumberLaporanPalsu {

    fun pantau(laporan: Laporan): Flow<Laporan> = flow {

        emit(laporan.copy(status = StatusLaporan.MENUNGGU))
        delay(1000)

        emit(laporan.copy(status = StatusLaporan.DIPROSES))
        delay(1000)

        emit(laporan.copy(status = StatusLaporan.SELESAI))
    }
}