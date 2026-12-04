package org.example.laporkampus

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlin.time.TimeSource

import org.example.laporkampus.model.Laporan
import org.example.laporkampus.model.StatusLaporan
import org.example.laporkampus.model.label

suspend fun ambilLaporan(id: Int): Laporan {
    delay(1000)
    return Laporan(
        id = id,
        judul = "Proyektor mati",
        deskripsi = "Proyektor tidak menyala",
        lokasi = "GKU 1 R201",
        foto = null,
        status = StatusLaporan.MENUNGGU
    )
}

suspend fun ambilRiwayat(id: Int): List<String> {
    delay(1500)
    return listOf("Dikirim 08.10", "Diterima 08.40")
}

suspend fun ukurWaktu() = coroutineScope {
    val mulaiBersamaan = TimeSource.Monotonic.markNow()

    val laporan1 = async { ambilRiwayat(1) }
    val laporan2 = async { ambilRiwayat(2) }

    laporan1.await()
    laporan2.await()

    val waktuBersamaan =
        mulaiBersamaan.elapsedNow().inWholeMilliseconds

    val mulaiBerurutan = TimeSource.Monotonic.markNow()

    ambilRiwayat(1)
    ambilRiwayat(2)

    val waktuBerurutan =
        mulaiBerurutan.elapsedNow().inWholeMilliseconds

    println("Waktu bersamaan: $waktuBersamaan ms")
    println("Waktu berurutan: $waktuBerurutan ms")
}

suspend fun ukurAsyncAwait() = coroutineScope {
    val waktu = TimeSource.Monotonic.markNow()

    // Kedua proses dijalankan secara bersamaan
    val tugasA = async {
        ambilLaporan(7)
    }

    val tugasB = async {
        ambilRiwayat(7)
    }

    // Mengambil hasil setelah kedua proses dimulai
    val a = tugasA.await()
    val b = tugasB.await()

    println("Judul laporan: ${a.judul}")
    println("Riwayat laporan: $b")
    println(
        "Waktu async-await: ${waktu.elapsedNow().inWholeMilliseconds} ms"
    )
}

suspend fun ujiCollectDuaKali() {

    val aliran = flow {
        println("Flow mulai dijalankan")

        delay(500)
        emit("Menunggu")

        delay(500)
        emit("Diproses")

        delay(500)
        emit("Selesai")
    }

    println("=== COLLECT PERTAMA ===")

    val mulaiPertama = TimeSource.Monotonic.markNow()

    aliran.collect {
        println("Status: $it")
    }

    println(
        "Durasi collect pertama: ${mulaiPertama.elapsedNow().inWholeMilliseconds} ms"
    )

    println("\n=== COLLECT KEDUA ===")

    val mulaiKedua = TimeSource.Monotonic.markNow()

    aliran.collect {
        println("Status: $it")
    }

    println(
        "Durasi collect kedua: ${mulaiKedua.elapsedNow().inWholeMilliseconds} ms"
    )
}

suspend fun ujiFilterMap() {

    println("=== UJI FILTER DAN MAP ===")

    val aliran = flowOf(
        StatusLaporan.MENUNGGU,
        StatusLaporan.DIPROSES,
        StatusLaporan.SELESAI
    )

    aliran
        .map { it.label() }
        .filter { it != "Menunggu" }
        .onEach { println("Log: $it") }
        .collect { println("Notifikasi: $it") }
}
