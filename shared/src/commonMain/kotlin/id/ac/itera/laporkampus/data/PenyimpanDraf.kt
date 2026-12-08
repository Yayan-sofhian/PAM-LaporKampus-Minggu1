package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.db.DrafQueries

interface PenyimpanDraf {
    fun ambil(): Pair<String, String>?
    fun simpan(judul: String, lokasi: String)
    fun hapus()
}

class DrafUji : PenyimpanDraf {
    var isi: Pair<String, String>? = null
    override fun ambil() = isi
    override fun simpan(judul: String, lokasi: String) { isi = judul to lokasi }
    override fun hapus() { isi = null }
}
