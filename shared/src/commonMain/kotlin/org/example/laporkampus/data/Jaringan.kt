package org.example.laporkampus.data

import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

// Modul 6, Langkah 6: satu HttpClient untuk seluruh aplikasi.
// - ContentNegotiation + json(): membaca/menulis JSON otomatis.
// - ignoreUnknownKeys: kunci JSON yang tidak dikenal diabaikan, tidak error.
// - HttpTimeout: menyerah setelah 10 detik tanpa jawaban (internet kampus kadang lambat).
// - expectSuccess: kode status selain 2xx dianggap error (melempar exception).
//
// HttpClient tanpa nama engine akan memakai engine yang ada di dependency
// platform (OkHttp di Android, CIO di desktop, Darwin di iOS).
fun buatClient() = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 10_000
    }
    expectSuccess = true
}
