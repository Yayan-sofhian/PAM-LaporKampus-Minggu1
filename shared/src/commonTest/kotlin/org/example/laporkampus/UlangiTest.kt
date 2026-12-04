package org.example.laporkampus

import kotlin.test.Test
import kotlin.test.assertEquals

class UlangiTest {

    @Test
    fun memanggilAksiSebanyakKali() {
        val hasil = mutableListOf<Int>()
        ulangi(3) { nomor -> hasil += nomor }
        assertEquals(listOf(1, 2, 3), hasil)
    }

    @Test
    fun nolKaliTidakMemanggilAksi() {
        var dipanggil = 0
        ulangi(0) { dipanggil++ }
        assertEquals(0, dipanggil)
    }
}