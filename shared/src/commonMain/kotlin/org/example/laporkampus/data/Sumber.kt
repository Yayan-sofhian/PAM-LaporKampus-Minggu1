package org.example.laporkampus.data

import kotlinx.coroutines.flow.Flow

// Modul 6, Langkah 9: interface Sumber yang sudah ada sejak Modul 2 kini
// ditambah dua fungsi: semua() untuk layar daftar dan kirim() untuk form.
// ViewModel dan layar hanya kenal interface ini, jadi sumber palsu bisa
// diganti sumber jaringan tanpa mengubah layar sama sekali.
interface Sumber<T> {
    suspend fun semua(): List<T>
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
    suspend fun kirim(baru: T): T
}
