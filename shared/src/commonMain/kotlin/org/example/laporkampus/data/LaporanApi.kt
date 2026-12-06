package org.example.laporkampus.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

// Modul 6, Langkah 7: alamat server disimpan di satu konstanta (tanpa garis
// miring di akhir), bukan ditulis berulang di setiap fungsi.
//
// - Desktop  : http://localhost:8080
// - Android emulator: ganti menjadi http://10.0.2.2:8080
//   (10.0.2.2 adalah localhost yang dilihat dari dalam emulator).
const val BASE_URL = "http://localhost:8080"

// LaporanApi hanya berurusan dengan HTTP. Tipe kembalian tiap fungsi yang
// menentukan bagaimana body() membaca JSON: List<LaporanDto> untuk daftar,
// LaporanDto untuk satu laporan. Semua fungsi suspend, jadi dipanggil dari coroutine.
class LaporanApi(private val client: HttpClient) {

    suspend fun semua(): List<LaporanDto> =
        client.get("$BASE_URL/laporan").body()

    suspend fun ambil(id: Int): LaporanDto =
        client.get("$BASE_URL/laporan/$id").body()

    suspend fun kirim(baru: LaporanBaruDto): LaporanDto =
        client.post("$BASE_URL/laporan") {
            contentType(ContentType.Application.Json)
            setBody(baru)
        }.body()
}
