package org.example.laporkampus.data

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException

// Modul 6, Langkah 8: pengguna tidak perlu membaca nama exception. Setiap jenis
// kegagalan diterjemahkan menjadi kalimat yang memberi tahu apa yang harus
// dilakukan. Dua exception kode status muncul karena expectSuccess = true.
// Saat internet mati, jenis exception-nya berbeda tiap engine, jadi cukup
// ditangkap di cabang else.
fun pesanUntuk(e: Throwable): String = when (e) {
    is HttpRequestTimeoutException ->
        "Server terlalu lama menjawab. Coba lagi."

    is ClientRequestException ->
        if (e.response.status.value == 404) "Laporan tidak ditemukan."
        else "Permintaan ditolak server."

    is ServerResponseException ->
        "Server sedang bermasalah. Coba lagi nanti."

    else ->
        "Tidak bisa terhubung. Periksa internet."
}
